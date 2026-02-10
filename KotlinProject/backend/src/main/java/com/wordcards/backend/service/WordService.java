package com.wordcards.backend.service;

import com.wordcards.backend.dto.WordRequest;
import com.wordcards.backend.dto.WordResponse;
import com.wordcards.backend.model.Word;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class WordService {

    private final AtomicLong nextId = new AtomicLong(1);
    private final Map<Long, Word> words = new ConcurrentHashMap<>();

    public List<WordResponse> getWordsByUserId(Long userId) {
        return words.values().stream()
                .filter(w -> w.getUserId().equals(userId))
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public WordResponse getById(Long id, Long userId) {
        Word w = words.get(id);
        if (w == null || !w.getUserId().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Word not found");
        }
        return toResponse(w);
    }

    public WordResponse create(WordRequest req, Long userId) {
        if (req.getEnglish() == null || req.getEnglish().isBlank() || req.getRussian() == null || req.getRussian().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "English and Russian required");
        }
        Long id = nextId.getAndIncrement();
        String createdAt = Instant.now().toString();
        Word word = new Word(id, userId, req.getEnglish().trim(), req.getRussian().trim(),
                nullToEmpty(req.getTranscription()), nullToEmpty(req.getExample()), createdAt);
        words.put(id, word);
        return toResponse(word);
    }

    public WordResponse update(Long id, WordRequest req, Long userId) {
        Word w = words.get(id);
        if (w == null || !w.getUserId().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Word not found");
        }
        String english = req.getEnglish() != null ? req.getEnglish().trim() : w.getEnglish();
        String russian = req.getRussian() != null ? req.getRussian().trim() : w.getRussian();
        Word updated = new Word(id, userId, english, russian,
                nullToEmpty(req.getTranscription()), nullToEmpty(req.getExample()), w.getCreatedAt());
        words.put(id, updated);
        return toResponse(updated);
    }

    public void delete(Long id, Long userId) {
        Word w = words.get(id);
        if (w == null || !w.getUserId().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Word not found");
        }
        words.remove(id);
    }

    private static String nullToEmpty(String s) {
        return s == null ? "" : s.trim();
    }

    private WordResponse toResponse(Word w) {
        return new WordResponse(w.getId(), w.getEnglish(), w.getRussian(), w.getTranscription(), w.getExample(), w.getCreatedAt());
    }
}

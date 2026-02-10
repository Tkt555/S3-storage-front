package com.wordcards.backend.controller;

import com.wordcards.backend.dto.WordRequest;
import com.wordcards.backend.dto.WordResponse;
import com.wordcards.backend.service.AuthService;
import com.wordcards.backend.service.WordService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/words")
public class WordsController {

    private final AuthService authService;
    private final WordService wordService;

    public WordsController(AuthService authService, WordService wordService) {
        this.authService = authService;
        this.wordService = wordService;
    }

    @GetMapping
    public ResponseEntity<List<WordResponse>> getWords(@RequestHeader(value = "Authorization", required = false) String auth) {
        Long userId = authService.getUserIdByToken(auth).orElse(null);
        if (userId == null) {
            return ResponseEntity.ok(List.of());
        }
        return ResponseEntity.ok(wordService.getWordsByUserId(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<WordResponse> getWord(@PathVariable Long id,
                                                 @RequestHeader(value = "Authorization", required = false) String auth) {
        Long userId = authService.getUserIdByToken(auth).orElse(null);
        if (userId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(wordService.getById(id, userId));
    }

    @PostMapping
    public ResponseEntity<WordResponse> createWord(@RequestBody WordRequest req,
                                                   @RequestHeader(value = "Authorization", required = false) String auth) {
        Long userId = authService.getUserIdByToken(auth).orElse(null);
        if (userId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(wordService.create(req, userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WordResponse> updateWord(@PathVariable Long id, @RequestBody WordRequest req,
                                                   @RequestHeader(value = "Authorization", required = false) String auth) {
        Long userId = authService.getUserIdByToken(auth).orElse(null);
        if (userId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(wordService.update(id, req, userId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWord(@PathVariable Long id,
                                           @RequestHeader(value = "Authorization", required = false) String auth) {
        Long userId = authService.getUserIdByToken(auth).orElse(null);
        if (userId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        wordService.delete(id, userId);
        return ResponseEntity.noContent().build();
    }
}

package com.wordcards.backend.model;

public class Word {
    private final Long id;
    private final Long userId;
    private final String english;
    private final String russian;
    private final String transcription;
    private final String example;
    private final String createdAt;

    public Word(Long id, Long userId, String english, String russian, String transcription, String example, String createdAt) {
        this.id = id;
        this.userId = userId;
        this.english = english;
        this.russian = russian;
        this.transcription = transcription;
        this.example = example;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public String getEnglish() { return english; }
    public String getRussian() { return russian; }
    public String getTranscription() { return transcription; }
    public String getExample() { return example; }
    public String getCreatedAt() { return createdAt; }
}

package com.wordcards.backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class WordResponse {
    private Long id;
    private String english;
    private String russian;
    private String transcription;
    private String example;
    @JsonProperty("createdAt")
    private String createdAt;

    public WordResponse(Long id, String english, String russian, String transcription, String example, String createdAt) {
        this.id = id;
        this.english = english;
        this.russian = russian;
        this.transcription = transcription;
        this.example = example;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public String getEnglish() { return english; }
    public String getRussian() { return russian; }
    public String getTranscription() { return transcription; }
    public String getExample() { return example; }
    public String getCreatedAt() { return createdAt; }
}

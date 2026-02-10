package com.wordcards.backend.dto;

public class WordRequest {
    private String english;
    private String russian;
    private String transcription;
    private String example;

    public String getEnglish() { return english; }
    public void setEnglish(String english) { this.english = english; }
    public String getRussian() { return russian; }
    public void setRussian(String russian) { this.russian = russian; }
    public String getTranscription() { return transcription; }
    public void setTranscription(String transcription) { this.transcription = transcription; }
    public String getExample() { return example; }
    public void setExample(String example) { this.example = example; }
}

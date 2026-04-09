package com.example.jobagent.model;

import com.example.jobagent.agent.SkillType;

import java.time.LocalDateTime;

public class TaskRecord {

    private String userId;
    private SkillType skillType;
    private String userMessage;
    private String resultSummary;
    private LocalDateTime createdAt;

    public TaskRecord() {
    }

    public TaskRecord(String userId, SkillType skillType, String userMessage, String resultSummary, LocalDateTime createdAt) {
        this.userId = userId;
        this.skillType = skillType;
        this.userMessage = userMessage;
        this.resultSummary = resultSummary;
        this.createdAt = createdAt;
    }

    public String getUserId() {
        return userId;
    }

    public SkillType getSkillType() {
        return skillType;
    }

    public String getUserMessage() {
        return userMessage;
    }

    public String getResultSummary() {
        return resultSummary;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setSkillType(SkillType skillType) {
        this.skillType = skillType;
    }

    public void setUserMessage(String userMessage) {
        this.userMessage = userMessage;
    }

    public void setResultSummary(String resultSummary) {
        this.resultSummary = resultSummary;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
package com.example.jobagent.model;

public class UserProfile {

    private String userId;
    private String resumeText;
    private String projectText;
    private String targetRole;
    private String preferredStyle;

    public UserProfile() {
    }

    public UserProfile(String userId, String resumeText, String projectText, String targetRole, String preferredStyle) {
        this.userId = userId;
        this.resumeText = resumeText;
        this.projectText = projectText;
        this.targetRole = targetRole;
        this.preferredStyle = preferredStyle;
    }

    public String getUserId() {
        return userId;
    }

    public String getResumeText() {
        return resumeText;
    }

    public String getProjectText() {
        return projectText;
    }

    public String getTargetRole() {
        return targetRole;
    }

    public String getPreferredStyle() {
        return preferredStyle;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setResumeText(String resumeText) {
        this.resumeText = resumeText;
    }

    public void setProjectText(String projectText) {
        this.projectText = projectText;
    }

    public void setTargetRole(String targetRole) {
        this.targetRole = targetRole;
    }

    public void setPreferredStyle(String preferredStyle) {
        this.preferredStyle = preferredStyle;
    }
}
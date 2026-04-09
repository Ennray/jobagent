package com.example.jobagent.agent;

public class SkillDefinition {

    private SkillType skillType;
    private String displayName;
    private String description;
    private String suggestedTool;
    private boolean needConfirm;

    public SkillDefinition() {
    }

    public SkillDefinition(SkillType skillType, String displayName, String description, String suggestedTool, boolean needConfirm) {
        this.skillType = skillType;
        this.displayName = displayName;
        this.description = description;
        this.suggestedTool = suggestedTool;
        this.needConfirm = needConfirm;
    }

    public SkillType getSkillType() {
        return skillType;
    }

    public void setSkillType(SkillType skillType) {
        this.skillType = skillType;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSuggestedTool() {
        return suggestedTool;
    }

    public void setSuggestedTool(String suggestedTool) {
        this.suggestedTool = suggestedTool;
    }

    public boolean isNeedConfirm() {
        return needConfirm;
    }

    public void setNeedConfirm(boolean needConfirm) {
        this.needConfirm = needConfirm;
    }
}
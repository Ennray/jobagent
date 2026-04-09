package com.example.jobagent.agent;

import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.Map;

@Component
public class SkillRegistry {

    private final Map<SkillType, SkillDefinition> skillMap = new EnumMap<>(SkillType.class);

    public SkillRegistry() {
        register(
                SkillType.JD_ANALYSIS,
                "JD分析",
                "提取岗位职责、技术栈、经验要求、学历要求和加分项",
                "extractJobInfo",
                false
        );

        register(
                SkillType.RESUME_MATCH,
                "简历匹配",
                "对比简历与岗位JD的匹配度，输出匹配点、能力缺口和优化建议",
                "matchResumeToJob",
                false
        );

        register(
                SkillType.PROJECT_REWRITE,
                "项目改写",
                "将项目经历改写为简历版、自我介绍版或STAR表达版",
                "rewriteProjectDescription",
                false
        );

        register(
                SkillType.INTERVIEW_PREP,
                "面试准备",
                "根据岗位和项目经历生成高频面试题、追问点和回答要点",
                "generateInterviewQuestions",
                false
        );

        register(
                SkillType.EMAIL_DRAFT,
                "邮件草拟",
                "生成岗位投递邮件或跟进邮件草稿",
                "draftApplicationEmail",
                true
        );

        register(
                SkillType.DELIVERY_PLAN,
                "投递计划",
                "生成岗位投递优先级和待办计划",
                "generateDeliveryPlan",
                false
        );

        register(
                SkillType.GENERAL_CHAT,
                "通用问答",
                "当无法明确识别任务时，进行通用对话",
                "none",
                false
        );
    }

    private void register(SkillType skillType, String displayName, String description, String suggestedTool, boolean needConfirm) {
        skillMap.put(skillType, new SkillDefinition(skillType, displayName, description, suggestedTool, needConfirm));
    }

    public SkillDefinition getSkill(SkillType skillType) {
        return skillMap.get(skillType);
    }

    public Map<SkillType, SkillDefinition> getAllSkills() {
        return skillMap;
    }
}
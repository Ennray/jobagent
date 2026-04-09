package com.example.jobagent.agent.router;

import com.example.jobagent.agent.SkillType;
import org.springframework.stereotype.Component;

@Component
public class TaskRouter {

    public SkillType route(String message) {
        if (message == null || message.isBlank()) {
            return SkillType.GENERAL_CHAT;
        }

        String text = message.toLowerCase();

        if ((text.contains("jd") || text.contains("岗位")) &&
                (text.contains("提取") || text.contains("分析") || text.contains("要求"))) {
            return SkillType.JD_ANALYSIS;
        }

        if (text.contains("匹配") || text.contains("适合我") || text.contains("符合这个岗位")) {
            return SkillType.RESUME_MATCH;
        }

        if (text.contains("改写") || text.contains("润色项目") || text.contains("自我介绍") || text.contains("star")) {
            return SkillType.PROJECT_REWRITE;
        }

        if (text.contains("面试题") || text.contains("模拟面试") || text.contains("追问") || text.contains("面试准备")) {
            return SkillType.INTERVIEW_PREP;
        }

        if (text.contains("邮件") || text.contains("投递信") || text.contains("跟进邮件")) {
            return SkillType.EMAIL_DRAFT;
        }

        if (text.contains("投递计划") || text.contains("待办") || text.contains("安排一下投递")) {
            return SkillType.DELIVERY_PLAN;
        }

        return SkillType.GENERAL_CHAT;
    }
}
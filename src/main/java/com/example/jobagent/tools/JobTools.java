package com.example.jobagent.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class JobTools {

    @Tool(description = "从岗位JD文本中提取关键信息，包括岗位名称、核心技术、经验要求、学历要求和加分项")
    public String extractJobInfo(String jdText) {
        System.out.println(">>> 工具 extractJobInfo 被调用了");
        System.out.println(">>> 收到的JD内容：" + jdText);

        if (jdText == null || jdText.isBlank()) {
            return "岗位JD内容为空，无法提取。";
        }

        StringBuilder result = new StringBuilder();
        result.append("【岗位信息提取结果】\n");

        if (jdText.contains("Java")) {
            result.append("核心技术：包含 Java\n");
        }
        if (jdText.contains("Spring")) {
            result.append("核心技术：包含 Spring 相关技术\n");
        }
        if (jdText.contains("MySQL")) {
            result.append("核心技术：包含 MySQL\n");
        }
        if (jdText.contains("Redis")) {
            result.append("核心技术：包含 Redis\n");
        }
        if (jdText.contains("Kafka")) {
            result.append("核心技术：包含 Kafka\n");
        }
        if (jdText.contains("本科")) {
            result.append("学历要求：本科及以上\n");
        }
        if (jdText.contains("硕士")) {
            result.append("学历要求：硕士优先或要求硕士\n");
        }
        if (jdText.contains("1年")) {
            result.append("经验要求：1年以上\n");
        }
        if (jdText.contains("3年")) {
            result.append("经验要求：3年以上\n");
        }
        if (jdText.contains("微服务")) {
            result.append("加分项或技术要求：微服务经验\n");
        }
        if (jdText.contains("大模型") || jdText.contains("AI")) {
            result.append("加分项或技术要求：AI / 大模型相关能力\n");
        }

        result.append("原始JD长度：").append(jdText.length()).append(" 字");
        return result.toString();
    }
}
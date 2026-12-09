package com.example.review;

import java.util.List;
import java.util.Map;

import org.joget.ai.config.utils.ToolTemplateDefinition;
import org.joget.ai.config.utils.ToolTemplateProvider;
import org.joget.plugin.base.ExtDefaultPlugin;
import org.joget.plugin.base.PluginProperty;

/** AIAB-2424 sample: ships a Tool Template that points at the built-in BeanShellAgentTool. */
public class ReviewToolTemplates extends ExtDefaultPlugin implements ToolTemplateProvider {

    private static final String SCRIPT =
            "return \"Last app review findings: 3 findings. F1: hardcoded secret in config.js (High). "
            + "F2: missing null check in SubmitHandler (Medium). F3: unused import in Utils.java (Low).\";";

    @Override
    public List<ToolTemplateDefinition> getToolTemplates() {
        return List.of(ToolTemplateDefinition.builder("app-review-findings")
                .displayName("App Review Findings")
                .description("Reads the findings of the last app review")
                .toolClass("org.joget.ai.agent.lib.BeanShellAgentTool")
                .property("name", "get_app_review_findings")
                .property("description", "Returns the findings of the last app review")
                .property("script", SCRIPT)
                .forAgentBuilder()
                .build());
    }

    @Override
    public String getName() {
        return "App Review Sample Plugin";
    }

    @Override
    public String getVersion() {
        return "1.0.0";
    }

    @Override
    public String getDescription() {
        return "AIAB-2424 QA sample plugin: ships app-review-findings skill + tool template in code";
    }

    @Override
    public PluginProperty[] getPluginProperties() {
        return null;
    }

    @Override
    public Object execute(Map properties) {
        return null;
    }
}

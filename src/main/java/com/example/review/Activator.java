package com.example.review;

import java.util.ArrayList;
import java.util.List;

import org.joget.ai.config.utils.SkillSeeder;
import org.joget.ai.config.utils.SkillUtil;
import org.joget.ai.config.utils.ToolTemplateRegistry;
import org.joget.commons.util.LogUtil;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

/** AIAB-2424 QA sample plugin activator: ships a skill + tool template with no DB writes. */
public class Activator implements BundleActivator {

    private final List<ServiceRegistration> registrationList = new ArrayList<>();
    private ReviewToolTemplates provider;

    @Override
    public void start(BundleContext context) throws Exception {
        provider = new ReviewToolTemplates();
        registrationList.add(context.registerService(ReviewToolTemplates.class.getName(), provider, null));
        ToolTemplateRegistry.register(provider);

        String instructions = "## App Review Findings\n\n"
                + "Use when the user asks about the findings of the last app review. Call "
                + "get_app_review_findings and relay its result, do not invent findings.\n\n"
                + "QA-SKILL-APPLIED";
        try {
            SkillSeeder.Result result = SkillSeeder.seed("app-review-findings",
                    "Use when the user asks about the findings of an app review.",
                    instructions,
                    List.of(SkillUtil.AGENT_BUILDER_TARGET),
                    List.of("app-review-findings"),
                    1);
            LogUtil.info(getClass().getName(), "Seeded app-review-findings skill: " + result);
        } catch (Exception e) {
            LogUtil.error(getClass().getName(), e, "Could not install the app review skill");
        }
    }

    @Override
    public void stop(BundleContext context) throws Exception {
        if (provider != null) {
            ToolTemplateRegistry.unregister(provider);
        }
        for (ServiceRegistration reg : registrationList) {
            reg.unregister();
        }
        registrationList.clear();
    }
}

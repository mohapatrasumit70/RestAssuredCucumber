package com.sumit.api.hooks;

import com.sumit.api.context.ScenarioContext;
import com.sumit.api.utils.LoggerUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;

/**
 * Cucumber lifecycle hooks.
 *
 * Report generation itself is handled automatically by the
 * tech.grasshopper:extentreports-cucumber7-adapter plugin (wired into TestRunner's
 * CucumberOptions plugin list) - it listens to Cucumber's own event bus and builds
 * the ExtentReports HTML report per feature/scenario/step with zero manual calls needed.
 *
 * These hooks are responsible for:
 *  - Tagging Log4j2 output with the active scenario name (ThreadContext), so every
 *    log line in automation.log / api-traffic.log is traceable back to its scenario.
 *  - Structured start/finish log markers for easy visual scanning of log files.
 */
public class Hooks {

    private static final Logger log = LoggerUtil.getLogger(Hooks.class);

    @Before
    public void beforeScenario(Scenario scenario) {
        ThreadContext.put("scenario", scenario.getName());
        log.info("================================================================");
        log.info("STARTING SCENARIO: {}", scenario.getName());
        log.info("TAGS: {}", scenario.getSourceTagNames());
        log.info("================================================================");
    }

    @After
    public void afterScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            log.error("SCENARIO FAILED: {}", scenario.getName());
        } else {
            log.info("SCENARIO PASSED: {}", scenario.getName());
        }
        log.info("FINISHED SCENARIO: {}", scenario.getName());
        log.info("================================================================\n");

        ThreadContext.clearAll();
    }

    @After
    public void afterScenario() {
        ScenarioContext.clear();
    }
}

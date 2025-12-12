package org.example;

import org.example.config.SettingsService;
import org.example.config.SystemSettings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.Trigger;
import org.springframework.scheduling.TriggerContext;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.Date;

@Component
public class DynamicCronScheduler {

    @Autowired
    private SettingsService settingsService;

    private ThreadPoolTaskScheduler scheduler;

    @PostConstruct
    public void startScheduler() {
        scheduler = new ThreadPoolTaskScheduler();
        scheduler.initialize();

        scheduler.schedule(() -> {
            System.out.println("Executing Report Job at " + new Date());

            // Call your main report generation logic here
            SystemSettings s = settingsService.current();
            // Example:
            // reportService.execute(s.getSqlInFolder(), s.getSqlOutFolder(), s.getFromDate(), s.getToDate());

        }, new Trigger() {
            @Override
            public Date nextExecutionTime(TriggerContext triggerContext) {
                try {
                    String cron = settingsService.current().getCronTime();

                    if (cron == null || cron.isEmpty()) {
                        cron = "0 0/2 * * * *"; // default every 2 minutes
                    }

                    return new CronTrigger(cron).nextExecutionTime(triggerContext);

                } catch (Exception e) {
                    return null;
                }
            }
        });
    }
}
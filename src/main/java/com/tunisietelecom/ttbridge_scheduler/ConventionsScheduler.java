package com.tunisietelecom.ttbridge_scheduler;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ConventionsScheduler {

    private final JdbcTemplate jdbcTemplate;

    @Scheduled(cron = "0 0 0 * * *") // every midnight
    public void deactivateExpiredConventions() {
        String sql = """
            UPDATE conventions
            SET active = FALSE
            WHERE end_date <= CURRENT_DATE
              AND active = TRUE
        """;

        int count = jdbcTemplate.update(sql);
        System.out.println("Deactivated conventions: " + count);
    }
}
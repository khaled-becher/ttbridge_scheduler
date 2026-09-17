package com.tunisietelecom.ttbridge_scheduler;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TransactionScheduler {
    private final JdbcTemplate jdbcTemplate;

    @Scheduled(cron = "0 0 0 * * *") // every midnight
    public void deactivateExpiredTransactions() {
        String sql = """
            UPDATE transactions t
            SET expired = TRUE,
                expiration_date = CURRENT_DATE
            FROM conventions c
            WHERE t.id_convention = c.id
              AND t.confirmed = TRUE
              AND t.amical_response_date IS NOT NULL
              AND c.transaction_validity IS NOT NULL
              AND t.expired = FALSE
              AND CURRENT_DATE >= (
                    t.amical_response_date
                    + (c.transaction_validity * INTERVAL '1 day')
              )
            """;

        int count = jdbcTemplate.update(sql);
        System.out.println("Deactivated transactions: " + count);
    }
}

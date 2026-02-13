package fr.doranco.ProjetTest.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class SessionSchemaInitializer implements ApplicationRunner {

    private final JdbcTemplate jdbcTemplate;
    private final Logger log = LoggerFactory.getLogger(SessionSchemaInitializer.class);

    public SessionSchemaInitializer(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void run(ApplicationArguments args) {
        try {
            // Create SPRING_SESSION table if missing
            jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS SPRING_SESSION ("
                    + "PRIMARY_ID CHAR(36) NOT NULL,"
                    + "SESSION_ID CHAR(36) NOT NULL,"
                    + "CREATION_TIME BIGINT NOT NULL,"
                    + "LAST_ACCESS_TIME BIGINT NOT NULL,"
                    + "MAX_INACTIVE_INTERVAL INT NOT NULL,"
                    + "EXPIRY_TIME BIGINT NOT NULL,"
                    + "PRINCIPAL_NAME VARCHAR(100),"
                    + "CONSTRAINT SPRING_SESSION_PK PRIMARY KEY (PRIMARY_ID)"
                    + ") ENGINE=InnoDB");

            // Indexes (wrap in try/catch because some MySQL versions do not support IF NOT EXISTS for indexes)
            try {
                jdbcTemplate.execute("CREATE UNIQUE INDEX SPRING_SESSION_IX1 ON SPRING_SESSION (SESSION_ID)");
            } catch (Exception ignored) {}
            try {
                jdbcTemplate.execute("CREATE INDEX SPRING_SESSION_IX2 ON SPRING_SESSION (EXPIRY_TIME)");
            } catch (Exception ignored) {}
            try {
                jdbcTemplate.execute("CREATE INDEX SPRING_SESSION_IX3 ON SPRING_SESSION (PRINCIPAL_NAME)");
            } catch (Exception ignored) {}

            // Create attributes table
            jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS SPRING_SESSION_ATTRIBUTES ("
                    + "SESSION_PRIMARY_ID CHAR(36) NOT NULL,"
                    + "ATTRIBUTE_NAME VARCHAR(200) NOT NULL,"
                    + "ATTRIBUTE_BYTES BLOB NOT NULL,"
                    + "CONSTRAINT SPRING_SESSION_ATTRIBUTES_PK PRIMARY KEY (SESSION_PRIMARY_ID, ATTRIBUTE_NAME),"
                    + "CONSTRAINT SPRING_SESSION_ATTRIBUTES_FK FOREIGN KEY (SESSION_PRIMARY_ID) REFERENCES SPRING_SESSION(PRIMARY_ID) ON DELETE CASCADE"
                    + ") ENGINE=InnoDB");

            log.info("Ensured SPRING_SESSION and SPRING_SESSION_ATTRIBUTES tables exist");
        } catch (Exception e) {
            log.error("Error ensuring SPRING_SESSION tables", e);
        }
    }
}

package fr.doranco.ProjetTest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

// Simple pre-initializer to create SPRING_SESSION tables before Spring context starts

@SpringBootApplication
public class ProjetTestApplication {

	public static void main(String[] args) {
		createSessionTablesIfNeeded();
		SpringApplication.run(ProjetTestApplication.class, args);
	}

	private static void createSessionTablesIfNeeded() {
		String url = System.getenv("DATABASE_URL");
		if (url == null || url.isBlank()) {
			url = System.getProperty("spring.datasource.url", "jdbc:mysql://127.0.0.1:3309/bdd_test?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
		}
		String user = System.getenv("DATABASE_USERNAME");
		if (user == null || user.isBlank()) {
			user = System.getProperty("spring.datasource.username", "UserBiblio2026#");
		}
		String pass = System.getenv("DATABASE_PASSWORD");
		if (pass == null) {
			pass = System.getProperty("spring.datasource.password", "UserBiblio2026#");
		}

		try (Connection c = DriverManager.getConnection(url, user, pass);
			 Statement s = c.createStatement()) {
			// Create tables if they don't exist
			s.execute("CREATE TABLE IF NOT EXISTS SPRING_SESSION (PRIMARY_ID CHAR(36) NOT NULL, SESSION_ID CHAR(36) NOT NULL, CREATION_TIME BIGINT NOT NULL, LAST_ACCESS_TIME BIGINT NOT NULL, MAX_INACTIVE_INTERVAL INT NOT NULL, EXPIRY_TIME BIGINT NOT NULL, PRINCIPAL_NAME VARCHAR(100), CONSTRAINT SPRING_SESSION_PK PRIMARY KEY (PRIMARY_ID)) ENGINE=InnoDB");
			try { s.execute("CREATE UNIQUE INDEX SPRING_SESSION_IX1 ON SPRING_SESSION (SESSION_ID)"); } catch (Exception ignore) {}
			try { s.execute("CREATE INDEX SPRING_SESSION_IX2 ON SPRING_SESSION (EXPIRY_TIME)"); } catch (Exception ignore) {}
			try { s.execute("CREATE INDEX SPRING_SESSION_IX3 ON SPRING_SESSION (PRINCIPAL_NAME)"); } catch (Exception ignore) {}
			s.execute("CREATE TABLE IF NOT EXISTS SPRING_SESSION_ATTRIBUTES (SESSION_PRIMARY_ID CHAR(36) NOT NULL, ATTRIBUTE_NAME VARCHAR(200) NOT NULL, ATTRIBUTE_BYTES BLOB NOT NULL, CONSTRAINT SPRING_SESSION_ATTRIBUTES_PK PRIMARY KEY (SESSION_PRIMARY_ID, ATTRIBUTE_NAME), CONSTRAINT SPRING_SESSION_ATTRIBUTES_FK FOREIGN KEY (SESSION_PRIMARY_ID) REFERENCES SPRING_SESSION(PRIMARY_ID) ON DELETE CASCADE) ENGINE=InnoDB");
			System.out.println("SPRING_SESSION tables ensured (pre-init)");
		} catch (Exception e) {
			System.err.println("Could not create SPRING_SESSION tables: " + e.getMessage());
		}
	}

}

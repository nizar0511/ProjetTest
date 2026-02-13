package fr.doranco.ProjetTest;

import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

public class JdbcConnectionTest {

    private String resolve(String raw, String envName) {
        String env = System.getenv(envName);
        if (env != null && !env.isBlank()) return env;
        if (raw == null) return null;
        // handle ${VAR:default} style
        if (raw.startsWith("${") && raw.contains(":")) {
            int colon = raw.indexOf(":");
            int end = raw.indexOf('}', colon);
            if (end > colon) return raw.substring(colon + 1, end);
        }
        return raw;
    }

    @Test
    public void testJdbcConnection() throws Exception {
        Properties p = new Properties();
        try (InputStream is = getClass().getResourceAsStream("/application.properties")) {
            if (is != null) p.load(is);
        }

        String rawUrl = p.getProperty("spring.datasource.url");
        String rawUser = p.getProperty("spring.datasource.username");
        String rawPass = p.getProperty("spring.datasource.password");

        String url = resolve(rawUrl, "DATABASE_URL");
        String user = resolve(rawUser, "DATABASE_USERNAME");
        String pass = resolve(rawPass, "DATABASE_PASSWORD");

        assertNotNull(url, "JDBC url is null");

        try (Connection c = DriverManager.getConnection(url, user, pass)) {
            assertNotNull(c);
            assertFalse(c.isClosed());
        }
    }
}

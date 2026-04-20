package com.gueut.infrastructure.persistence;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

/**
 * Testcontainers configuration for integration tests
 * Provides a PostgreSQL container for database testing
 */
@TestConfiguration
public class TestContainerConfiguration {

    @Bean
    public static PostgreSQLContainer<?> postgresContainer() {
        PostgreSQLContainer<?> container = new PostgreSQLContainer<>(
                DockerImageName.parse("postgres:15-alpine")
        )
                .withDatabaseName("gueut_test")
                .withUsername("gueut_user")
                .withPassword("gueut_password")
                .withReuse(true);
        
        if (!container.isRunning()) {
            container.start();
        }
        
        return container;
    }
}

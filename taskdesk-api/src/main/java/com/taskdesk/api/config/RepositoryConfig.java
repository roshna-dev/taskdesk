package com.taskdesk.api.config;

import com.taskdesk.repository.InMemoryTicketRepository;
import com.taskdesk.repository.TicketRepository;
import com.taskdesk.repository.JdbcTicketRepository;
import javax.sql.DataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

@Configuration
public class RepositoryConfig {

    @Bean
    @Profile("memory")
    public TicketRepository inMemoryTicketRepository() {
        return new InMemoryTicketRepository();
    }

    @Bean
    @Profile("jdbc")
    public TicketRepository jdbcTicketRepository(DataSource dataSource) {
        try {
            return new JdbcTicketRepository(dataSource.getConnection());
        } catch (java.sql.SQLException e) {
            throw new RuntimeException("Failed to connect to database." + e.getMessage());
        }
    }
}
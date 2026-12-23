package com.college;

import com.college.utils.Definitions;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Bean
    public HikariDataSource dataSource(DataSourceProperties properties) {
        Definitions.validateTeamName();
        HikariDataSource dataSource = properties.initializeDataSourceBuilder()
                .type(HikariDataSource.class).build();
        // כל חיבור חדש יעבוד בסכמת הצוות, גם כשהשרת מטפל בכמה בקשות במקביל.
        dataSource.setSchema(Definitions.TEAM_NAME);
        return dataSource;
    }
}

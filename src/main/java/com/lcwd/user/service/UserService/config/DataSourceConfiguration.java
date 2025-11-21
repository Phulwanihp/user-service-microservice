package com.lcwd.user.service.UserService.config;

import com.lcwd.user.service.UserService.utility.AWSSecretsManagerUtils;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import javax.sql.DataSource;

@Configuration
public class DataSourceConfiguration {

    @Value("${spring.datasource.url}")
    private String urlSecretName;

    @Value("${spring.datasource.username}")
    private String usernameSecretName;

    @Value("${spring.datasource.password}")
    private String passwordSecretName;

    private final AWSSecretsManagerUtils awsSecretsManagerUtils;

    public DataSourceConfiguration(AWSSecretsManagerUtils awsSecretsManagerUtils) {
        this.awsSecretsManagerUtils = awsSecretsManagerUtils;
    }

    @Bean
    @Primary
    public DataSource dataSource() throws Exception {
        // Each secret might itself be a JSON containing a field like "url", "username", etc.
        String url = awsSecretsManagerUtils.getSecretField(urlSecretName, "url");
        String username = awsSecretsManagerUtils.getSecretField(usernameSecretName, "username");
        String password = awsSecretsManagerUtils.getSecretField(passwordSecretName, "password");

        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(url);
        config.setUsername(username);
        config.setPassword(password);
        config.setDriverClassName("com.mysql.cj.jdbc.Driver");
        config.setMaximumPoolSize(10);
        config.setMinimumIdle(2);
        config.setIdleTimeout(30000);

        return new HikariDataSource(config);
    }
}

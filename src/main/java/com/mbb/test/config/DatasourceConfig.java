package com.mbb.test.config;

import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EntityScan("com.mbb.test.entity")
@EnableJpaRepositories(
    basePackages = {"com.mbb.test.repository"})
@EnableTransactionManagement
public class DatasourceConfig {

}

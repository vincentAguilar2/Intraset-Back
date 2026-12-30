package com.metrica.intraset.config.db;


import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

import jakarta.persistence.EntityManagerFactory;

@Configuration
@EnableJpaRepositories(
	    basePackages = "com.metrica.intraset.credentials.repo",
	    entityManagerFactoryRef = "credentialsEntityManagerFactory",
	    transactionManagerRef = "credentialsTransactionManager"
	)
public class CredentialsDbConfiguration {
	@Bean
	@ConfigurationProperties("spring.datasource.credentials")
	public DataSource credentialsDataSource() {
	    return DataSourceBuilder.create().build();
	}
	
	
	@Bean
	public LocalContainerEntityManagerFactoryBean credentialsEntityManagerFactory(EntityManagerFactoryBuilder builder,
			@Qualifier("credentialsDataSource") DataSource dataSource) {
		return builder
				.dataSource(dataSource)
				.packages("com.metrica.intraset.credentials.model")
				.persistenceUnit("credentials_db")
				.build();
	}
	
	@Bean
	public PlatformTransactionManager credentialsTransactionManager(
	        @Qualifier("credentialsEntityManagerFactory") EntityManagerFactory emf) {
	    return new JpaTransactionManager(emf);
	}
	
	
}

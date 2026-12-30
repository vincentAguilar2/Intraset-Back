package com.metrica.intraset.config.db;

import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

import jakarta.persistence.EntityManagerFactory;

@Configuration
@EnableJpaRepositories(
	    basePackages = "com.metrica.intraset.app.repo",
	    entityManagerFactoryRef = "appEntityManagerFactory",
	    transactionManagerRef = "appTransactionManager"
	)
public class AppDbConfiguration {
	@Primary
	@Bean
	@ConfigurationProperties("spring.datasource.app")
	public DataSource appDataSource() {
		return DataSourceBuilder.create().build();
	}

	@Primary
	@Bean
	public LocalContainerEntityManagerFactoryBean appEntityManagerFactory(EntityManagerFactoryBuilder builder,
			@Qualifier("appDataSource") DataSource dataSource) {

		return builder
				.dataSource(dataSource)
				.packages("com.metrica.intraset.app.model")
				.persistenceUnit("app_db")
				.build();
	}
	
	@Bean
	public PlatformTransactionManager appTransactionManager(
	        @Qualifier("appEntityManagerFactory") EntityManagerFactory emf) {
	    return new JpaTransactionManager(emf);
	}
}

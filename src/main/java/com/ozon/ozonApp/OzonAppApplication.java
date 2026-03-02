package com.ozon.ozonApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DelegatingDataSource;

import javax.sql.DataSource;

@SpringBootApplication
public class OzonAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(OzonAppApplication.class, args);
	}

}

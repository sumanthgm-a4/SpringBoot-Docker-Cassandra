package com.example.springboot_cassandra_docker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.cassandra.repository.config.EnableCassandraRepositories;

@SpringBootApplication
@EnableCassandraRepositories
public class SpringbootCassandraDockerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootCassandraDockerApplication.class, args);
	}

}

package com.example.springboot_cassandra_docker.repository;

import java.util.List;

import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.stereotype.Repository;

import com.example.springboot_cassandra_docker.model.User;

@Repository
public interface UserRepo extends CassandraRepository<User, Integer> {

    List<User> findByAgeGreaterThan(int age);

}

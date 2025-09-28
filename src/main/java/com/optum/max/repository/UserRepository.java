package com.optum.max.repository;

import org.springframework.data.repository.CrudRepository;

import com.optum.max.entity.User;

public interface UserRepository extends CrudRepository<User, Integer>{

}

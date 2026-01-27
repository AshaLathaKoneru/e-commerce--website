package com.example.demo.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.users;
@Repository
public interface usersrepository extends CrudRepository<users, Integer>  {

	users findByEmail(String email);

	void deleteByEmail(String email);

}

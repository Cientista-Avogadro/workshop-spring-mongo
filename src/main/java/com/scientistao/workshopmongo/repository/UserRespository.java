package com.scientistao.workshopmongo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.scientistao.workshopmongo.domain.User;

@Repository
public interface UserRespository extends MongoRepository<User, String> {

}

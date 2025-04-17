package com.carlossant47.backendexample.repository;

import com.carlossant47.backendexample.entitys.Person;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface PersonRepository extends CrudRepository<Person, Long> {

    List<Person> findByActiveIsTrue();
    List<Person> findByNameContaining(String name);
    List<Person> findByNameContainingOrLastNameContaining(String name, String lastName);
}

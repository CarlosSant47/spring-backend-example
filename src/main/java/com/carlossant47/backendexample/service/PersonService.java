package com.carlossant47.backendexample.service;


import com.carlossant47.backendexample.entitys.Operation;
import com.carlossant47.backendexample.entitys.Person;
import com.carlossant47.backendexample.model.PersonModel;
import com.carlossant47.backendexample.model.PersonRequestModel;
import com.carlossant47.backendexample.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PersonService {

    private final PersonRepository personRepository;

    public PersonModel findPersonById(Long id) {
        final Optional<Person> personModel = personRepository.findById(id);
        if(!personModel.isPresent()) {
            throw new RuntimeException("Person not found");
        }
        return PersonModel.fromEntity(personModel.get());
    }

    public PersonModel createPerson(PersonRequestModel personRequestModel) {
        final Person person = new Person();
        person.setName(personRequestModel.getName());
        person.setLastName(personRequestModel.getLastName());
        person.setBirthDate(personRequestModel.getBirthDate());
        person.setActive(true);
        return PersonModel.PERSON_PERSON_MODEL_FUNCTION.apply(personRepository.save(person));
    }
}

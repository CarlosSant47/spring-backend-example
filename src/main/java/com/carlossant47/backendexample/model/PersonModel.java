package com.carlossant47.backendexample.model;


import com.carlossant47.backendexample.entitys.Person;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.function.Function;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PersonModel implements Serializable {

    private static final long serialVersionUID = 1L;

    private String name;
    private String id;


    public static PersonModel fromEntity(Person person) {
        return new PersonModel(person.getName(), person.getId());
    }

    public static final Function<Person, PersonModel> PERSON_PERSON_MODEL_FUNCTION = person -> new PersonModel(person.getName(), person.getId());
}

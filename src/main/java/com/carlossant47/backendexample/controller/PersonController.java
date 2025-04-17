package com.carlossant47.backendexample.controller;


import com.carlossant47.backendexample.model.PersonModel;
import com.carlossant47.backendexample.model.PersonRequestModel;
import com.carlossant47.backendexample.service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/person")
@RequiredArgsConstructor
public class PersonController {

    private final PersonService personService;

    @GetMapping("/{id}")
    public PersonModel findPersonById(@PathVariable Long id) {
        return personService.findPersonById(id);
    }


    @PostMapping
    public ResponseEntity<PersonModel> createPerson(@RequestBody PersonRequestModel personRequestModel) {
        return ResponseEntity.ok(personService.createPerson(personRequestModel));
    }
}

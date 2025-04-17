package com.carlossant47.backendexample.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class PersonRequestModel implements Serializable {

    private static final long serialVersionUID = 1L;

    private String name;
    private String lastName;
    private LocalDate birthDate;
}

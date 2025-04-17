package com.carlossant47.backendexample.entitys;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import static jakarta.persistence.FetchType.LAZY;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "address", indexes = {
        @Index(name = "address_id_person_idx", columnList = "id_person"),
        @Index(name = "address_id_address_idx", columnList = "id_address"),

})
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_address")
    private String id;

    @Column(nullable = false, name = "street")
    private String street;

    @Column(nullable = false, name = "city")
    private String city;

    @Column(nullable = false, name = "state")
    private String state;

    @Column(nullable = false, name = "country")
    private String country;

    @Column(nullable = false, name = "zip_code")
    private String zipCode;

    @Column(nullable = false, name = "id_person")
    private String personId;

    @ManyToOne(fetch = LAZY)
    @JsonBackReference
    @Getter
    @JoinColumn(name = "id_person", referencedColumnName = "id_person", insertable = false, updatable = false)
    private Person person;
}

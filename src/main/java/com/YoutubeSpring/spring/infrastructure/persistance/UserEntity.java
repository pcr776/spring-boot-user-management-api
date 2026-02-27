package com.YoutubeSpring.spring.infrastructure.persistance;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public final class UserEntity {

    @Id
    @GeneratedValue
    private final Long id;
    private final String firstName;
    private final String lastName;

    public UserEntity(
            Long id,
            String firstName,
            String lastName
    ){
      this.id = id;
      this.firstName = firstName;
      this.lastName = lastName;
    }

    public Long getId() {
        return id;
    }

    public Long id() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String firstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String lastName() {
        return lastName;
    }
}

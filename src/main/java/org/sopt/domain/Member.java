package org.sopt.domain;

import java.time.LocalDate;

public class Member {

    private final Long id;
    private final String name;
    private final String email;
    private final LocalDate birthDate;
    private final Gender gender;

    public Member(Long id, String name, String email, LocalDate birthDate, Gender gender) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.birthDate = birthDate;
        this.gender = gender;
    }

    public Member(String name, String email, LocalDate birthDate, Gender gender) {
        this(null, name, email, birthDate, gender);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public Gender getGender() {
        return gender;
    }
}

package com.example.test3.network.domains.models;

public class Users {
    public Integer id;
    public String email;
    public String password;
    public String firstName;
    public String lastName;
    public String surname;
    public String dateOfBirth;
    public Integer gender;
    public String token;
    public Users(String email, String password){
        this.email = email;
        this.password = password;
    }
    public Users(String email, String password, String firstName, String lastName, String surname, Integer gender ){
        this.email = email;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.surname = surname;
        this.gender = gender;
    }
}

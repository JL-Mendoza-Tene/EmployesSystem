package com.rex.employment_system.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;


@Entity
public class Employee {
    @Id
    @GeneratedValue
    int id;

    @NotBlank(message = "You must type a first name")
    @Pattern(
        regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$", 
        message = "Only letters and spaces")
    String firstName;

    
    @Pattern(
        regexp = "^$|^(?!\\s+$)[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$",
        message = "You cannot type white spaces here")
    String middleName;

    @NotBlank(message = "You must type a last name")
    @Pattern(
        regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$", 
        message = "Only letters and spaces")
    String lastName;

    
    @NotNull(message = "Birthdate is mandatory")
    @Past(message = "Birth date should be older than today")
    LocalDate birthDate;

    @NotBlank(message = "You must type a position")
    String position;

    @Override
    public String toString() {
        return "Employee [id=" + id + ", firstName=" + firstName + ", middleName=" + middleName + ", lastName="
                + lastName + ", birthDate=" + birthDate + ", position=" + position + "]";
    }

    public Employee(){
    }

    public Employee(int id, String firstName, String middleName, String lastName, LocalDate birthDate,String position) {
        this.id = id;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.position = position;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}

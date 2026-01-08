package com.rex.employment_system.repository.specification;

import java.time.LocalDate;

import org.springframework.data.jpa.domain.Specification;

import com.rex.employment_system.model.Employee;

public class EmployeeSpecification {
    public static Specification<Employee> firstNameEquals(String firstName){
        return (root, query, cb) ->
            firstName == null ? cb.conjunction()
                              : cb.equal(cb.lower(root.get("firstName")), firstName.toLowerCase());
    }

    public static Specification<Employee> middleNameEquals(String middleName){
        return (root, query, cb) ->
            middleName == null ? cb.conjunction()
                               : cb.equal(cb.lower(root.get("middleName")), middleName.toLowerCase());
    }

    public static Specification<Employee> lastNameEquals(String lastName){
        return (root, query, cb) ->
            lastName == null  ? cb.conjunction()
                              : cb.equal(cb.lower(root.get("lastName")), lastName.toLowerCase());
    }
    
    public static Specification<Employee> birthDateEquals(LocalDate birthDate) {
        return (root, query, cb) ->
            birthDate == null ? cb.conjunction()
                              : cb.equal(root.get("birthDate"), birthDate);
    }

    public static Specification<Employee> positionEquals(String position){
        return (root, query, cb) ->
            position == null ?  cb.conjunction()
                             :  cb.equal(cb.lower(root.get("position")), position.toLowerCase());
    }

    public static Specification<Employee> firstNameLike(String firstName){
        return (root, query, cb) ->
            firstName == null ? cb.conjunction()
                              : cb.like(cb.lower(root.get("firstName")), "%" + firstName.toLowerCase() + "%");
    }

    public static Specification<Employee> middleNameLike(String middleName){
        return (root, query, cb) ->
            middleName == null ? cb.conjunction()
                               : cb.like(cb.lower(root.get("middleName")), "%" + middleName.toLowerCase() + "%");
    }

    public static Specification<Employee> lastNameLike(String lastName){
        return (root, query, cb) ->
            lastName == null  ? cb.conjunction()
                              : cb.like(cb.lower(root.get("lastName")), "%" + lastName.toLowerCase() + "%");
    }
    
    public static Specification<Employee> positionLike(String position){
        return (root, query, cb) ->
            position == null ?  cb.conjunction()
                             :  cb.like(cb.lower(root.get("position")), "%" +  position.toLowerCase() + "%" );
    }
}

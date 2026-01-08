
package com.rex.employment_system.service.implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.repository.support.Repositories;
import org.springframework.stereotype.Service;

import com.rex.employment_system.model.Employee;
import com.rex.employment_system.model.dto.SearchEmployeeDTO;
import com.rex.employment_system.repository.EmployeeRepository;
import com.rex.employment_system.repository.specification.EmployeeSpecification;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

 
    public boolean findIfEmployeeExists(Employee employee) {
        if(employee.getMiddleName().isBlank())
            employee.setMiddleName(null);
        Specification<Employee> spec =
            Specification.where(EmployeeSpecification.firstNameEquals(employee.getFirstName()))
                         .and(EmployeeSpecification.middleNameEquals(employee.getMiddleName()))
                         .and(EmployeeSpecification.lastNameEquals(employee.getLastName()))
                         .and(EmployeeSpecification.birthDateEquals(employee.getBirthDate()));
     
        List<Employee> results = employeeRepository.findAll(spec);
        return results.isEmpty();
    }

    public boolean  addNewEmployee(Employee employee){
        if(findIfEmployeeExists(employee)){
            employeeRepository.save(employee);
            return true;
        }
        return false;
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public List<Employee> getSpecificEmployees(SearchEmployeeDTO searchEmployeeDTO){
        Employee employee = new Employee(0, "", "", "", null, "");
        employee.setFirstName(searchEmployeeDTO.getFirstName());
        employee.setLastName(searchEmployeeDTO.getLastName());
        employee.setPosition(searchEmployeeDTO.getPosition());

        Specification<Employee> spec = 
            Specification.where(EmployeeSpecification.firstNameLike(searchEmployeeDTO.getFirstName()))
                         .and(EmployeeSpecification.lastNameLike(searchEmployeeDTO.getLastName()))
                         .and(EmployeeSpecification.positionLike(searchEmployeeDTO.getPosition()));
        return employeeRepository.findAll(spec);
 
    }

    public Employee getSpecificEmployeeById(int id){
        Optional<Employee> employee = employeeRepository.findById(id);
        if(employee.isPresent()){
            return employee.get();
        }
        return null;
    }

    public boolean updateEmployee(Employee employee){
        if(!findIfEmployeeExists(employee)){
            System.out.println("""
                    

                    ERROR CON EL FINDING

                    """);
            return false;
        }
        if(!employeeRepository.findById(employee.getId()).isPresent()){
            System.out.println("""
                    

                    ERROR CON EL REPO

                    """);
            return false;
        }
        employeeRepository.save(employee);
        return true;
    }
}


package com.example.empGraphQL.graphql;


import com.example.empGraphQL.domain.Employee;
import com.example.empGraphQL.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@RequiredArgsConstructor
@Controller
public class EmployeeGraphQLController {

  private final EmployeeRepository employeeRepository;

  @QueryMapping
  public List<Employee> getEmployees() {
    return employeeRepository.findAll();
  }

  @QueryMapping
  public Employee getEmployee(@Argument Long id) {
    return employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("Employee Not Found"));
  }

  @MutationMapping
  public Employee createEmployee(@Argument EmployeeInput input) {
    Employee emp = Employee.builder()
            .name(input.name())
            .age(input.age())
            .job(input.job())
            .language(input.language())
            .pay(input.pay())
            .build();

    return employeeRepository.save(emp);
  }

  @MutationMapping
  public Employee updateEmployee(@Argument Long id, @Argument EmployeeInput input) {
    Employee emp = employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("Employee Not Found"));
    emp.setName(input.name());
    emp.setAge(input.age());
    emp.setJob(input.job());
    emp.setLanguage(input.language());
    emp.setPay(input.pay());
    return employeeRepository.save(emp);
  }

  @MutationMapping
  public Boolean deleteEmployee(@Argument Long id) {
    if (employeeRepository.findById(id).isEmpty()) {
      throw new IllegalArgumentException("Employee Not Found");
    }
    employeeRepository.deleteById(id);
    return true;
  }

}

package com.example.jpa;

import com.example.jpa.entity.Dept;
import com.example.jpa.entity.Employee;
import com.example.jpa.repository.DeptRepository;
import com.example.jpa.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.lang.reflect.Member;
import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class JpaRunner implements ApplicationRunner{
    private final EmployeeRepository employeeRepository;
    private final DeptRepository deptRepository;

    @Override
    public void run(ApplicationArguments args){
        Dept dept1=Dept.builder().deptName("Development").deptLoc("Seoul").build();
        Dept dept2=Dept.builder().deptName("Sales").deptLoc("Seoul").build();
        Employee employee1=Employee.builder().employeeName("홍길동").salary(500L).dept(dept1).build();
        Employee employee2=Employee.builder().employeeName("임꺽정").salary(480L).dept(dept1).build();
        Employee employee3=Employee.builder().employeeName("고길동").salary(470L).dept(dept2).build();

        deptRepository.save(dept1);
        deptRepository.save(dept2);

        employeeRepository.save(employee1);
        employeeRepository.save(employee2);
        employeeRepository.save(employee3);

        List<Employee> employeeList=employeeRepository.findAll();
        employeeList.forEach(employee -> log.info("{}", employee));
        List<Employee> employeeListByOrder=employeeRepository.findAllByOrderBySalaryDesc();
        employeeListByOrder.forEach(employee -> log.info("{}", employee));
    }
}

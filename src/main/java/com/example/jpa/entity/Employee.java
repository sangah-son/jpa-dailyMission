package com.example.jpa.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.Date;

@Entity
@Getter
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EntityListeners(AuditingEntityListener.class)
public class Employee {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long employeeId;
    private String employeeName;
    private Long salary;
    @CreatedDate
    private Date hiredDate;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="dept_id", nullable = false)
    @ToString.Exclude
    private Dept dept;

    @Builder
    public Employee(String employeeName, Long salary, Dept dept){
        this.employeeName=employeeName;
        this.salary=salary;
        this.dept=dept;

    }
}

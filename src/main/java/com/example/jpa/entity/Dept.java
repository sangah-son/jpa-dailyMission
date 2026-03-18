package com.example.jpa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Dept {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long deptNo;
    private String deptName;
    private String deptLoc;

    @Builder
    public Dept (String deptName, String deptLoc){
        this.deptName=deptName;
        this.deptLoc=deptLoc;
    }

}

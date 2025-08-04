package com.scoressystem.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Reports {
    private Integer id;
    private String studentId;
    private String bloodType;
    private Double height;
    private Double speed;

    private Student student;
}

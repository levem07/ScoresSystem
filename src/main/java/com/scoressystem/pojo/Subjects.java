package com.scoressystem.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Subjects {
    private Integer id;
    private String name;
    private String description;
    private Integer hours;
    private int del;

}

package com.scoressystem.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Teacher {
    private Integer id;
    private String tname;
    private String tpass;
    private Integer tage;
    private Integer tsex;
    private Integer tdel;
}

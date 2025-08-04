package com.scoressystem.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Grade {

    private Integer id;
    private String gradename;
    private String loc;

    private List<Teacher> teacherList;
}

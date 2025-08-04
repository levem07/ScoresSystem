package com.scoressystem.test;

import com.scoressystem.mapper.TeacherMapper;
import com.scoressystem.pojo.Teacher;
import org.junit.Before;
import org.junit.Test;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TestTeacher {

    TeacherMapper teacherMapper = null;

    @Before
    public void init() {
        ClassPathXmlApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        //此处：MyBatis框架底层使用内置的JDK动态代理设计模式，给TeacherMapper接口，自动生成了一个实现类(代理类) 的对象
        teacherMapper = applicationContext.getBean("teacherMapper", TeacherMapper.class);
    }

    @Test
    public void testFindAll() {
        List<Teacher> teachers = teacherMapper.findAll();
        for (Teacher teacher : teachers) {
            System.out.println(teacher);
        }
    }

    @Test
    public void testFindById() {
        Teacher teacher = teacherMapper.findById(1);
        System.out.println(teacher);
    }

    @Test
    public void testInsert() {
        Teacher teacher = new Teacher(null, "老何", "123456", 40, 1, 0);
        int result = teacherMapper.insert(teacher);
        System.out.println(result>0?"新增成功":"新增失败");
        System.out.println("新增成功的ID是: " + teacher.getId());
    }

    @Test
    public void testUpdate() {
        Teacher teacher = new Teacher(3, "李四", "654321", 35, 0, 0);
        int result = teacherMapper.update(teacher);
        System.out.println("Update Result: " + result);
    }

    @Test
    public void testDelete() {
        int result = teacherMapper.delete(3);
        System.out.println("Delete Result: " + result);
    }


    @Test
    public void testFindByName() {
        List<Teacher> teachers = teacherMapper.findByName("%文%");
        for (Teacher teacher : teachers) {
            System.out.println(teacher);
        }
    }

    @Test
    public void testFindByAge() {
        // 假设我们要查找年龄在25到35岁之间的教师
        Map<String, Object> ageMap = new HashMap<>();
        ageMap.put("minAge", 20);
        ageMap.put("maxAge", 29);
        List<Teacher> teachers = teacherMapper.findByAge(ageMap);
        for (Teacher teacher : teachers) {
            System.out.println(teacher);
        }
    }

    @Test
    public void testFindByPage() {
        Map<String, Object> pageMap = new HashMap<>();
        pageMap.put("startIndex", 0); // 起始索引
        pageMap.put("pageSize", 3); // 每页大小
        List<Teacher> teachers = teacherMapper.findByPage(pageMap);
        for (Teacher teacher : teachers) {
            System.out.println(teacher);
        }
    }

    @Test
    public void testGetTeacherInfo() {
        Map<String, Object> teacherInfo = teacherMapper.getTeacherInfo();
        System.out.println("Teacher Info: " + teacherInfo);
    }

}

package com.scoressystem.test;

import com.scoressystem.mapper.StudentMapper;
import com.scoressystem.pojo.Student;
import com.scoressystem.pojo.Teacher;
import org.junit.Before;
import org.junit.Test;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TestStudent {
    StudentMapper studentMapper;


    @Before
    public void init() {
        ClassPathXmlApplicationContext beanFactory = new ClassPathXmlApplicationContext("applicationContext.xml");
        studentMapper = beanFactory.getBean(StudentMapper.class);
    }

    @Test
    public void testSelectAllStudents() {

        Map<String, Object> map = new HashMap<>();
        map.put("sex", "女");
        map.put("age", 12);
        List<Student> students = studentMapper.selectAllstudents(map);
        for (Student student : students) {
            System.out.println(student);
        }
    }

    @Test
    public void testSelectStudentById() {
        Student s = new Student();
        s.setStudentNo(2017231388);
        s.setStudentName("老周");
        int i = studentMapper.updateStudent(s);
        System.out.println(1 > 0 ? "更新成功" : "更新失败");
    }

    @Test
    public void testDeleteStudents() {
        String[] studentNos = {"2017231388", "201723145"};
        int result = studentMapper.deleteStudents(studentNos);
        System.out.println("删除成功的条数是：" + result);
    }

    @Test
    public void testAddStudents() {
        Student s1 = new Student(201723150, "赵六", "男", 0, 21, null);
        Student s2 = new Student(201723151, "钱七", "女", 0, 22, null);
        List<Student> students = new ArrayList<>();
        students.add(s1);
        students.add(s2);
        int result = studentMapper.addStudents(students);
        System.out.println("新增成功的条数是：" + result);
    }

    @Test
    public void testFindStudentInfoById() {
        Integer studentNo = 201723143;
        Student student = studentMapper.findStudentInfoById(studentNo);
        System.out.println("学生信息：" + student);
        for (Teacher teacher : student.getTeacherList()) {
            System.out.println("教师信息：" + teacher);
        }


    }

    @Test
    public void testGetAllStudentsBySname() {
        String studentName = "张三";
        List<Student> students = studentMapper.getAllStudentsBySname("");
        for (Student student : students) {
            System.out.println(student);
        }
    }

    @Test
    public void getStudentByUser() {
        Integer studentNo = 201723132;
        //Student student = studentMapper.getStudentById(studentNo);
        Student student = studentMapper.getStudentByUser(studentNo,"201723132");
        if (student != null) {
            System.out.println("学生信息：" + student);
        } else {
            System.out.println("未找到学生信息");
        }
    }

}

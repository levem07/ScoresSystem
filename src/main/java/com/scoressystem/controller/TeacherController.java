package com.scoressystem.controller;

import com.scoressystem.pojo.Teacher;
import com.scoressystem.service.TeacherService;
import com.scoressystem.utils.Results;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;
import java.util.List;

@RestController
@RequestMapping("/teacher")
public class TeacherController{

    @Resource
    TeacherService teacherService;

    @RequestMapping("/login")
    public Results login(String userName, String password,
                         String userCode, HttpSession session) {

        Object sysCodeObj = session.getAttribute("systemCode");
        if (sysCodeObj == null) {
            return new Results<>("0", "验证码已过期，请刷新重试");
        }
        String sysCode = sysCodeObj.toString();
        if (!sysCode.equalsIgnoreCase(userCode)) {
            return new Results<>("0", "验证码错误");
        }
        Teacher teacher = teacherService.getTeacherByName(userName, password);
        if (teacher == null){
            return new Results<>("2", "用户名或密码错误");
        } else {
            session.setAttribute("nowusername", userName);
            return new Results<>("1", "登录成功", teacher,0);
        }
    }

}

package org.example.tliascontroller;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.example.tliaspojo.Result;
import org.example.tliasservice.EmpService;
import org.example.tliasservice.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequestMapping("/report")
@RestController
public class ReportController {

    @Resource
    private EmpService empService;
    @Resource
    private StudentService studentService;
    @GetMapping("/empGenderData")
    public Result empGenderData(){
        log.info("查询员工性别数据");
        return Result.success(empService.getData());
    }

    @GetMapping("/empJobData")
    public Result empJobDate(){
        log.info("查询员工职位数据");
        return Result.success(empService.getJobData());
    }

    @GetMapping("/studentDegreeData")
    public Result studentDegreeData(){
        log.info("查询学生学历数据");
        return Result.success(studentService.getStuDegree());
    }

    @GetMapping("/studentCountData")
    public Result studentCountDate(){
        log.info("查询每个班级学生数");
        return Result.success(studentService.getStuCount());
    }
}

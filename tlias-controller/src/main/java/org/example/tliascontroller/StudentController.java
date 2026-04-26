package org.example.tliascontroller;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.example.tliaspojo.*;
import org.example.tliaspojo.anno.LogAnno;
import org.example.tliasservice.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/students")
@RestController
public class StudentController {

    @Resource
    private StudentService studentService;

    @GetMapping
    public Result list(PageStuRequest pageRequest){
        log.info("查询所有学生");
        return Result.success(studentService.list(pageRequest));
    }
    @LogAnno
    @DeleteMapping("/{ids}")
    public Result deleteById(@PathVariable List<Integer> ids){
        log.info("删除学生Id:{}", ids);
        studentService.deleteById(ids);
        return Result.success();
    }
    @LogAnno
    @PostMapping
    public Result add(@RequestBody Student student){
        log.info("添加学生:{}", student);
        studentService.add(student);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        log.info("查询学生Id:{}", id);
        return Result.success(studentService.getById(id));
    }
    @LogAnno
    @PutMapping
    public Result update(@RequestBody Student student){
        log.info("要修改的学生信息为:{}",student);
        studentService.update(student);
        return Result.success();
    }
    @LogAnno
    @PutMapping("/violation/{id}/{score}")
    public Result updateStatus(@PathVariable Integer id, @PathVariable short score){
        log.info("修改学生Id:{}的状态为:{}", id, score);
        studentService.updateStatus(id, score);
        return Result.success();
    }
}

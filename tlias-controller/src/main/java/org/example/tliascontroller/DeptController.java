package org.example.tliascontroller;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.example.tliaspojo.Dept;
import org.example.tliaspojo.Result;
import org.example.tliaspojo.anno.LogAnno;
import org.example.tliasservice.DeptService;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {

    @Resource
    private DeptService deptService;

    @GetMapping
    public Result list(){
        log.info("查询所有部门");
        return Result.success(deptService.list());
    }

    @LogAnno
    @DeleteMapping
    public Result deleteById(Integer id){
        log.info("删除部门Id:{}", id);
        deptService.deleteById(id);
        return Result.success();
    }
    @LogAnno
    @PostMapping
    public Result add(@RequestBody Dept dept){
        log.info("添加部门:{}", dept);
        deptService.add(dept);
        return Result.success();
    }


    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        log.info("查询部门Id:{}", id);
        return Result.success(deptService.getById(id));
    }
    @LogAnno

    @PutMapping
    public Result update(@RequestBody Dept dept){
        log.info("更新部门:{}", dept);
        deptService.update(dept);
        return Result.success();
    }
}

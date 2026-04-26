package org.example.tliascontroller;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.example.tliaspojo.Emp;
import org.example.tliaspojo.PageRequest;
import org.example.tliaspojo.Result;
import org.example.tliaspojo.anno.LogAnno;
import org.example.tliasservice.EmpService;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@Slf4j
@RequestMapping("/emps")
@RestController
public class EmpController {

    @Resource
    private EmpService empService;

    @GetMapping
    public Result list(PageRequest pageRequest) {
        log.info("分页查询所有员工:页数 {},页数大小 {}", pageRequest.getPage(), pageRequest.getPageSize());
        return Result.success(empService.list(pageRequest));
    }
    @LogAnno
    @DeleteMapping
    public Result deleteById(@RequestParam("ids") List<Integer> ids) {
        log.info("删除员工Id:{}", ids);
        empService.deleteById(ids);
        return Result.success();
    }
    @LogAnno

    @PostMapping
    public Result add(@RequestBody Emp emp) throws IOException {
        log.info("添加员工:{}", emp);
        empService.add(emp);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info("查询员工Id:{}", id);
        return Result.success(empService.getById(id));
    }
    @LogAnno
    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("更新员工:{}", emp);
        empService.update(emp);
        return Result.success();
    }

    @GetMapping("/list")
    public Result list() {
        log.info("查询所有员工");
        return Result.success(empService.findAll());
    }
}


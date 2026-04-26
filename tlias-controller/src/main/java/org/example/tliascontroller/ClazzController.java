package org.example.tliascontroller;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.example.tliaspojo.*;
import org.example.tliaspojo.anno.LogAnno;
import org.example.tliasservice.ClazzService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Slf4j
@RequestMapping("/clazzs")
@RestController
public class ClazzController {

    @Resource
    private ClazzService clazzService;
    @GetMapping
    public Result pageFind(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize
    ) {
        PageRequest pageRequest = new PageRequest();
        pageRequest.setName(name);
        pageRequest.setBeginDate(begin);
        pageRequest.setEndDate(end);
        pageRequest.setPage(page);
        pageRequest.setPageSize(pageSize);
        log.info("分页查询所有班级");
        PageResult<ClazzResult> pageResult = clazzService.pageFind(pageRequest);
        return Result.success(pageResult);
    }
    @LogAnno
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id){
        log.info("删除班级Id:{}", id);
        clazzService.deleteById(id);
        return Result.success();
    }
    @LogAnno
    @PostMapping
    public Result add(@RequestBody RequestClazz c){
        Clazz clazz = new Clazz();
        clazz.setName(c.getName());
        clazz.setRoom(c.getRoom());
        clazz.setBegin(LocalDate.parse(c.getBeginDate()));
        clazz.setEnd(LocalDate.parse(c.getEndDate()));
        clazz.setMasterId(c.getMasterId());
        clazz.setSubject(c.getSubject());
        log.info("添加班级:{}", clazz);
        clazzService.add(clazz);
        return Result.success();
    }
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        log.info("查询班级Id:{}", id);
        return Result.success(clazzService.getById(id));
    }
    @LogAnno
    @PutMapping
    public Result update(@RequestBody ClazzQuray clazz){
        log.info("更新班级:{}", clazz);
        clazzService.update(clazz);
        return Result.success();
    }
    @GetMapping("/list")
    public Result list(){
        log.info("查询所有班级");
        return Result.success(clazzService.list());
    }
}

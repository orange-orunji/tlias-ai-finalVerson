package org.example.tliascontroller;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.example.tliaspojo.Result;
import org.example.tliasservice.LogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class LogController {
    @Resource
    private LogService logService;

    @GetMapping("/log/page")
    public Result log(Integer page, Integer pageSize){



        log.info("log获取日志操作信息");
        return Result.success(logService.pageFind(page,pageSize));
    }
}

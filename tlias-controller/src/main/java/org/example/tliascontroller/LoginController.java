package org.example.tliascontroller;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.example.tliaspojo.Result;
import org.example.tliaspojo.UserLoginInformation;
import org.example.tliaspojo.anno.LogAnno;
import org.example.tliasservice.EmpService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.UnsupportedEncodingException;

@Slf4j
@RequestMapping("/login")
@RestController
public class LoginController {

    @Resource
    private EmpService empService;
    @LogAnno
    @PostMapping
    public Result login(@RequestBody UserLoginInformation use) throws UnsupportedEncodingException {
        log.info("用户名:{},密码:{}", use.getUsername(), use.getPassword());
        Object login = empService.login(use);
        return Result.success(login);
    }
}

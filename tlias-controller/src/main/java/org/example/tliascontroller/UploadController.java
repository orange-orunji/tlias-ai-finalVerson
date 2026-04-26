package org.example.tliascontroller;

import lombok.extern.slf4j.Slf4j;
import org.example.tliaspojo.Result;
import org.example.tliasutils.util.AliyunOSSOperator;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Objects;

@Slf4j
@RestController
public class UploadController {

    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        if (log.isInfoEnabled()) log.info("上传文件，参数：file={}", file.getOriginalFilename());
        String utl = AliyunOSSOperator.upload(file.getBytes(), Objects.requireNonNull(file.getOriginalFilename()));
        if (log.isInfoEnabled()) log.info("上传文件成功，返回：{}", utl);
        return Result.success(utl);
    }
}

package org.example.tliasutils.util;

import com.aliyun.oss.OSS;
import com.aliyun.oss.model.ObjectMetadata;
import com.aliyun.oss.model.PutObjectResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

@Component
public class OssUtil {
    @Value("${aliyun.oss.region}")
    private static OSS ossClient;
    @Value("${aliyun.oss.bucketName}")
    private static String bucketName;
    @Value("${aliyun.oss.endpoint}")
    private static String endpoint;



    public static String upload(MultipartFile file) throws IOException {
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String fileName = UUID.randomUUID().toString().replace("-", "") + extension;
        
        InputStream inputStream = file.getInputStream();
        ObjectMetadata metadata = new ObjectMetadata();
        metadata.setContentType(file.getContentType());
        
        PutObjectResult result = ossClient.putObject(bucketName, fileName, inputStream, metadata);

        return "https://" + bucketName + "." + endpoint + "/" + fileName;
    }

    public void delete(String fileUrl) {
        String host = "https://" + bucketName + "." + endpoint + "/";
        if (fileUrl.startsWith(host)) {
            String fileName = fileUrl.substring(host.length());
            ossClient.deleteObject(bucketName, fileName);
        }
    }
}

package org.example.tliaspojo.AOP;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import org.example.tliaspojo.anno.LogAnno;

@Slf4j
@Component
@Aspect
public class GrableAop {

    @Pointcut("@annotation(org.example.tliaspojo.anno.LogAnno)")
    public void pointcut() {
    }
    @Around("pointcut()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        long l = System.currentTimeMillis();
        log.info("【AOP】开始执行方法：{}", joinPoint.getSignature().getName());
        Object result = joinPoint.proceed();
        log.info("【AOP】方法执行耗时：{}ms", System.currentTimeMillis() - l);
        log.info("【AOP】结束执行方法：{}", joinPoint.getSignature().getName());
        return result;
    }
}

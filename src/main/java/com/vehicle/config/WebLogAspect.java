package com.vehicle.config;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

@Aspect
@Component
@Slf4j
public class WebLogAspect {

    private final ObjectMapper objectMapper = new ObjectMapper();

    // 定义切点：扫描 controller 包下所有方法
    @Pointcut("execution(public * com.vehicle.controller..*.*(..))")
    public void webLog() {}

    @Around("webLog()")
    public Object doAround(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        // 1. 获取请求信息
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = attributes.getRequest();

        // 2. 准备参数打印（过滤掉 Request/Response/File 等无法序列化的对象）
        Object[] args = joinPoint.getArgs();
        Object[] logArgs = new Object[args.length];
        for (int i = 0; i < args.length; i++) {
            if (args[i] instanceof HttpServletRequest || args[i] instanceof MultipartFile) {
                continue;
            }
            logArgs[i] = args[i];
        }

        Object result = null;
        try {
            // --- 打印请求日志 ---
            log.info("========================================== 开始 ==========================================");
            log.info("请求地址   : {}", request.getRequestURL().toString());
            log.info("请求方式   : {}", request.getMethod());
            log.info("调用方法   : {}.{}", joinPoint.getSignature().getDeclaringTypeName(), joinPoint.getSignature().getName());
            log.info("来源 IP    : {}", request.getRemoteAddr());
            log.info("请求参数   : {}", toJsonStr(logArgs));

            // 3. 执行目标方法
            result = joinPoint.proceed();

            // --- 打印响应日志 ---
            log.info("响应结果   : {}", toJsonStr(result));

        } catch (Throwable e) {
            log.error("请求异常   : {}", e.getMessage());
            throw e; // 异常继续抛出，交给全局异常处理器
        } finally {
            // --- 打印耗时 ---
            long timeTaken = System.currentTimeMillis() - startTime;
            log.info("执行耗时   : {} ms", timeTaken);
            log.info("========================================== 结束 ==========================================");
        }

        return result;
    }

    /**
     * 辅助方法：转 JSON 字符串
     */
    private String toJsonStr(Object obj) {
        if (obj == null) return "";
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            return String.valueOf(obj);
        }
    }
}
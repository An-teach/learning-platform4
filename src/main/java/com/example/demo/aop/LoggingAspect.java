package com.example.demo.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    @Around("execution(* com.example.demo.service.*.*(..))")
    public Object logDatabaseOperations(ProceedingJoinPoint joinPoint) throws Throwable {
        
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();

        System.out.println("[AOP CRUD 監控] 準備執行資料庫操作方法: [" + methodName + "] | 接收參數: [" + Arrays.toString(args) + "]");

        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTime;

        System.out.println("[AOP CRUD 監控] 資料庫操作結束: [" + methodName + "] | 操作耗時: [" + executionTime + "] 毫秒");

        return result;
    }
}
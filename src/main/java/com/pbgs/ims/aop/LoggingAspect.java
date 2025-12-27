package com.pbgs.ims.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    // Apply to all controller & service methods
    @Pointcut("execution(* com.pbgs.ims.controller..*(..)) || execution(* com.pbgs.ims.service..*(..))")
    public void applicationLayer() {}

    @Before("applicationLayer()")
    public void logBefore(JoinPoint joinPoint) {
        logger.info("➡️ Entering method: {}",
                joinPoint.getSignature().toShortString());
    }

    @AfterReturning(pointcut = "applicationLayer()", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        logger.info("✅ Successfully executed: {}",
                joinPoint.getSignature().toShortString());
    }

    @AfterThrowing(pointcut = "applicationLayer()", throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable ex) {
        logger.error("❌ Exception in method: {} | Message: {}",
                joinPoint.getSignature().toShortString(),
                ex.getMessage());
    }

    @After("applicationLayer()")
    public void logAfter(JoinPoint joinPoint) {
        logger.info("⬅️ Exiting method: {}",
                joinPoint.getSignature().toShortString());
    }
}

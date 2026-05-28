package app.product.kiemtradaugio.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class BookServiceAspect {

    @Pointcut("execution(* app.product.kiemtradaugio.service.impl.*.*(..))")
    public void serviceMethodsPointcut() {
    }

    @Before("serviceMethodsPointcut()")
    public void logBefore(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        log.debug("Method: {} - Parameters: {}", methodName, Arrays.toString(args));
    }

    @AfterReturning(pointcut = "serviceMethodsPointcut()", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        log.info("Method: {} - Return value: {}", methodName, result);
    }

    @AfterThrowing(pointcut = "serviceMethodsPointcut()", throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Exception ex) {
        String methodName = joinPoint.getSignature().getName();
        log.error("Method: {} - Exception: {}", methodName, ex.getMessage(), ex);
    }
}

package az.turing.ecommerce.ms_user.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class AllServicesAop {

    @Before(value = "execution(* az.turing.ecommerce.ms_user.service.impl.*.*(..))")
    public void beforeAllMethodsInServiceLayer(JoinPoint joinPoint)  {
        log.info("Method location: {}", joinPoint.getSignature());
        log.info("Argument count: {}", joinPoint.getArgs().length);
    }

    @AfterReturning(value = "execution(* az.turing.ecommerce.ms_user.service.impl.*.*(..))", returning = "result")
    public void afterAllMethodsInServiceLayer(Object result) {
        log.info("Method result type: {}", result == null ? "null" : result.getClass().getSimpleName());
    }
}

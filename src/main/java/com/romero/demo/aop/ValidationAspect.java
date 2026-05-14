package com.romero.demo.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class ValidationAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(ValidationAspect.class);


    @Around("execution(* com.romero.demo.service.StudentService.*(..)) && args(id)")
    public Object validateUpdate(ProceedingJoinPoint pjp, int id) throws Throwable {

        if (id < 0) {
            id = -id;
        }

        Object object = pjp.proceed(new Object[]{id});

        return object;
    }

}

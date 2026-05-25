package com.rikkeistore.aspect;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;

@Aspect
@Component
public class SystemMonitorAspect {
    private static final Logger log = LoggerFactory.getLogger(SystemMonitorAspect.class);
    private static final String LOGGED_EXCEPTIONS_ATTRIBUTE =
            SystemMonitorAspect.class.getName() + ".loggedExceptions";

    @AfterThrowing(pointcut = "execution(* com.rikkeistore.service..*(..))", throwing = "exception")
    public void logServiceException(JoinPoint joinPoint, Exception exception) {
        if (!markAsLogged(exception)) {
            return;
        }

        String className = joinPoint.getSignature().getDeclaringType().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        String requestId = MDC.get("requestId");

        log.error("[{}] - [{}.{}] - Error: {}", requestId, className, methodName, exception.getMessage());
    }

    @SuppressWarnings("unchecked")
    private boolean markAsLogged(Exception exception) {
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        if (requestAttributes == null) {
            return true;
        }

        Set<Exception> loggedExceptions = (Set<Exception>) requestAttributes.getAttribute(
                LOGGED_EXCEPTIONS_ATTRIBUTE,
                RequestAttributes.SCOPE_REQUEST
        );

        if (loggedExceptions == null) {
            loggedExceptions = Collections.newSetFromMap(new IdentityHashMap<>());
            requestAttributes.setAttribute(
                    LOGGED_EXCEPTIONS_ATTRIBUTE,
                    loggedExceptions,
                    RequestAttributes.SCOPE_REQUEST
            );
        }

        return loggedExceptions.add(exception);
    }
}

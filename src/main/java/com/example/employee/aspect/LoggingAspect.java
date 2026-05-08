package com.example.employee.aspect;

import com.example.employee.constant.MessageKey;
import com.example.employee.service.MessageService;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    private final MessageService messageService;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public LoggingAspect(MessageService messageService) {
        this.messageService = messageService;
    }

    @Pointcut("execution(* com.example.employee.controller.*.*(..))")
    public void apiEndpoints() {
    }

    @Around("apiEndpoints()")
    public Object logApiCall(ProceedingJoinPoint joinPoint) throws Throwable {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String method = request.getMethod();
        String uri = request.getRequestURI();
        String timestamp = LocalDateTime.now().format(FORMATTER);
        
        // Determine language from request header or default to English
        Locale locale = getLocaleFromRequest(request);

        // Log API Start
        String startMessage = messageService.getMessage(MessageKey.API_START, 
                new Object[]{method, uri, timestamp}, locale);
        log.info(startMessage);

        long startTime = System.currentTimeMillis();
        int httpStatus = 200;

        try {
            Object result = joinPoint.proceed();
            httpStatus = 200; // Default to 200 OK
            return result;
        } catch (Exception e) {
            httpStatus = getHttpStatusFromException(e);
            String errorMessage = messageService.getMessage(MessageKey.API_ERROR, 
                    new Object[]{method, uri, e.getMessage(), timestamp}, locale);
            log.error(errorMessage, e);
            throw e;
        } finally {
            long responseTime = System.currentTimeMillis() - startTime;
            String endTimestamp = LocalDateTime.now().format(FORMATTER);
            
            // Log API End
            String endMessage = messageService.getMessage(MessageKey.API_END, 
                    new Object[]{method, uri, httpStatus, responseTime, endTimestamp}, locale);
            log.info(endMessage);
        }
    }

    private Locale getLocaleFromRequest(HttpServletRequest request) {
        String lang = request.getHeader("Accept-Language");
        if (lang != null && lang.contains("vi")) {
            return new Locale("vi", "VN");
        }
        return Locale.ENGLISH;
    }

    private int getHttpStatusFromException(Exception e) {
        String exceptionName = e.getClass().getName();
        if (exceptionName.contains("ResponseStatusException")) {
            // Try to extract status code from ResponseStatusException
            try {
                return Integer.parseInt(e.getMessage().replaceAll("[^0-9]", "").substring(0, 3));
            } catch (Exception ignored) {
                return 500;
            }
        }
        return 500;
    }
}


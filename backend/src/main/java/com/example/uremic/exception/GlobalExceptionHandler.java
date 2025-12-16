package com.example.uremic.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class)
    public Map<String, Object> handleException(Exception e) {
//        logger.error("系统异常：", e);
        e.printStackTrace();
        Map<String, Object> res = new HashMap<>();
        res.put("code", 500);
        res.put("msg", "服务器异常，请联系管理员！");
        res.put("error", e.getMessage());
        return res;
    }
} 
package com.manufacture.ops.common.logging;

import com.manufacture.ops.common.security.SecurityUtils;
import com.manufacture.ops.modules.system.entity.SysOperationLog;
import com.manufacture.ops.modules.system.service.SysOperationLogService;
import javax.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class OperationLogAspect {

    private final SysOperationLogService operationLogService;
    private final ObjectProvider<HttpServletRequest> requestProvider;

    @Around("@annotation(operationLog)")
    public Object around(ProceedingJoinPoint joinPoint, OperationLog operationLog) throws Throwable {
        long start = System.currentTimeMillis();
        Throwable error = null;
        Object result = null;
        try {
            result = joinPoint.proceed();
            return result;
        } catch (Throwable ex) {
            error = ex;
            throw ex;
        } finally {
            try {
                HttpServletRequest request = requestProvider.getIfAvailable();
                SysOperationLog logRecord = new SysOperationLog();
                logRecord.setModule(operationLog.module());
                logRecord.setOperationType(operationLog.type());
                logRecord.setOperator(SecurityUtils.getCurrentUsername("anonymous"));
                logRecord.setRequestUri(request == null ? null : request.getRequestURI());
                logRecord.setRequestMethod(request == null ? null : request.getMethod());
                logRecord.setCostMillis((int) (System.currentTimeMillis() - start));
                logRecord.setStatus(error == null ? 1 : 0);
                logRecord.setErrorMessage(error == null ? null : error.getMessage());
                logRecord.setOperateTime(LocalDateTime.now());
                operationLogService.save(logRecord);
            } catch (Exception ex) {
                log.warn("Save operation log failed: {}", ex.getMessage());
            }
        }
    }
}


package com.example.aspect;

import com.example.entity.AuditLog;
import com.example.repository.AuditLogRepository;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Aspect
@Component
public class AuditAspect {

    @Autowired
    private AuditLogRepository auditLogRepository;

    @AfterReturning(pointcut = "execution(* com.example.repository.*.save(..))", returning = "result")
    public void logAfterSave(JoinPoint joinPoint, Object result) {
        if (result == null) return;
        
        String entityName = result.getClass().getSimpleName();
        if(entityName.equals("AuditLog")) return; // Prevent infinite loop

        String username = "system";
        if (SecurityContextHolder.getContext().getAuthentication() != null && 
            SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof UserDetails) {
            username = ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();
        }

        AuditLog log = AuditLog.builder()
                .action("SAVE/UPDATE")
                .entityName(entityName)
                .entityId(null) // Hard to get generic ID without reflection, skipping for demo
                .performedBy(username)
                .timestamp(LocalDateTime.now())
                .details(joinPoint.getSignature().toShortString())
                .build();
                
        auditLogRepository.save(log);
    }
}

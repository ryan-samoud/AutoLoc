package tn.esprit.autoloc.autolocapi.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.aop.framework.AopProxyUtils;
import org.springframework.stereotype.Component;

import java.util.logging.Level;
import java.util.logging.Logger;

@Aspect
@Component
public class RepositoryLogging {

    private final Logger logger = Logger.getLogger(getClass().getName());

    @Around("this(org.springframework.data.repository.Repository) && execution(public * *(..))")
    public Object log(ProceedingJoinPoint pjp) throws Throwable {
        String cls = AopProxyUtils.proxiedUserInterfaces(pjp.getThis())[0].getSimpleName();
        String method = pjp.getSignature().getName();
        logger.log(Level.INFO, "Début {0}.{1}", new Object[]{cls, method});
        try {
            return pjp.proceed();
        } finally {
            logger.log(Level.INFO, "Fin {0}.{1}", new Object[]{cls, method});
        }
    }
}
package tn.esprit.autoloc.autolocapi.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.logging.Level;
import java.util.logging.Logger;

@Aspect
@Component
public class ServiceTiming {

    private final Logger logger = Logger.getLogger(getClass().getName());

    @Around("within(tn.esprit.autoloc.autolocapi.service..*) && execution(public **(..))")
    public Object time(ProceedingJoinPoint pjp) throws Throwable {
        long start = System.nanoTime();
        try {
            return pjp.proceed();
        } finally {
            long ms = (System.nanoTime() - start) / 1_000_000;
            logger.log(Level.INFO, "{0}.{1} exécuté en {2} ms", new Object[]{
                    pjp.getSignature().getDeclaringType().getSimpleName(),
                    pjp.getSignature().getName(),
                    String.valueOf(ms)});
        }
    }
}
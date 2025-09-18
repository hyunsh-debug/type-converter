package com.btp.fep.dummy.config.aspect;

import com.btp.fep.dummy.config.webclient.Header;
import com.btp.fep.dummy.util.DateUtil;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
@EnableAspectJAutoProxy
public class HeaderAspect {

    @Around("execution(* com.btp.fep.dummy.service.*.*.*.process(..))")
    public Object execute(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        for (Object arg : args) {
            if(arg instanceof Header) {
                Header header = (Header) arg;
                header.setErrOcYn("N");
                header.setRspSysStdEtxtRcvT(DateUtil.getDetailNowString());
                header.setRspSysStdEtxtSendT(DateUtil.getDetailNowString());
            }
        }

        return joinPoint.proceed();
    }
}

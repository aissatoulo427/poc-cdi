package com.demo.cdi.aveccdi.interceptor;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

import java.util.logging.Logger;

/**
 * Intercepteur : logique transverse (audit, log, transaction, securite...)
 * executee AUTOUR des methodes des beans annotes @Audited.
 * Doit etre active dans beans.xml (section <interceptors>).
 */
@Audited
@Interceptor
@Priority(Interceptor.Priority.APPLICATION)
public class AuditInterceptor {

    private static final Logger LOGGER = Logger.getLogger(AuditInterceptor.class.getName());

    @AroundInvoke
    public Object audit(final InvocationContext context) throws Exception {
        final String methode = context.getTarget().getClass().getSuperclass().getSimpleName()
                + "#" + context.getMethod().getName();
        final long debut = System.nanoTime();
        LOGGER.info(">>> [AUDIT] appel de " + methode);
        try {
            return context.proceed(); // appel de la methode reelle
        } finally {
            final long dureeMicros = (System.nanoTime() - debut) / 1000;
            LOGGER.info("<<< [AUDIT] fin de " + methode + " (" + dureeMicros + " microsecondes)");
        }
    }
}

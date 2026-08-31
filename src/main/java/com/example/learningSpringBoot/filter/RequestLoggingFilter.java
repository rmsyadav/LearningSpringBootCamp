package com.example.learningSpringBoot.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(RequestLoggingFilter.class);

    public RequestLoggingFilter() {
        log.debug("RequestLoggingFilter instantiated");
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String uri = request.getRequestURI();
        // Exclude actuator and static resources from logging
        return uri.startsWith("/actuator") || uri.startsWith("/static") || uri.contains(".css") || uri.contains(".js") || uri.startsWith("/swagger") || uri.startsWith("/webjars");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        long startTime = System.nanoTime();
        String method = request.getMethod();
        String uri = request.getRequestURI();
        String queryString = request.getQueryString();

        log.debug("doFilterInternal start: {} {}?{}", method, uri, queryString);
        log.info("Incoming request -> method={}, uri={}, query={}", method, uri, queryString);

        try {
            filterChain.doFilter(request, response);
        } finally {
            long elapsedMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - startTime);
            log.info("Completed request -> method={}, uri={}, status={}, durationMs={}",
                    method, uri, response.getStatus(), elapsedMs);
        }
    }
}

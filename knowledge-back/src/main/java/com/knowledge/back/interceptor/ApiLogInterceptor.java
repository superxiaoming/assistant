package com.knowledge.back.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
public class ApiLogInterceptor implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(ApiLogInterceptor.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        long startTime = System.currentTimeMillis();
        request.setAttribute("startTime", startTime);

        String requestUri = request.getRequestURI();
        String httpMethod = request.getMethod();
        String queryString = request.getQueryString();

        logger.info("====== API Request Start ======");
        logger.info("URL: {} {}", httpMethod, requestUri);
        if (queryString != null && !queryString.isEmpty()) {
            logger.info("QueryString: {}", queryString);
        }

        try {
            RequestWrapper requestWrapper = new RequestWrapper(request);
            String body = requestWrapper.getBody();
            if (body != null && !body.isEmpty()) {
                logger.info("Request Body: {}", body);
            }
        } catch (Exception e) {
            logger.debug("Failed to read request body: {}", e.getMessage());
        }

        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
            ModelAndView modelAndView) {
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
            Exception ex) {
        long startTime = (Long) request.getAttribute("startTime");
        long endTime = System.currentTimeMillis();
        long executeTime = endTime - startTime;

        String requestUri = request.getRequestURI();
        String httpMethod = request.getMethod();
        int status = response.getStatus();

        if (ex != null) {
            logger.error("====== API Request Error ======");
            logger.error("URL: {} {}", httpMethod, requestUri);
            logger.error("Status: {}", status);
            logger.error("Execute Time: {} ms", executeTime);
            logger.error("Exception: {}", ex.getMessage(), ex);
        } else {
            logger.info("====== API Request End ======");
            logger.info("URL: {} {}", httpMethod, requestUri);
            logger.info("Status: {}", status);
            logger.info("Execute Time: {} ms", executeTime);
        }
        logger.info("================================\n");
    }
}

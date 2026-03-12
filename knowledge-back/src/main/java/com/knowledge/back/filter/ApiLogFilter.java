package com.knowledge.back.filter;

import com.knowledge.back.interceptor.RequestWrapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class ApiLogFilter implements Filter {

    private static final Logger logger = LoggerFactory.getLogger(ApiLogFilter.class);

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String requestUri = httpRequest.getRequestURI();
        String httpMethod = httpRequest.getMethod();

        if (requestUri.startsWith("/api") || requestUri.startsWith("/")) {
            long startTime = System.currentTimeMillis();

            logger.info("====== API Request Start ======");
            logger.info("URL: {} {}", httpMethod, requestUri);

            String queryString = httpRequest.getQueryString();
            if (queryString != null && !queryString.isEmpty()) {
                logger.info("QueryString: {}", queryString);
            }

            try {
                RequestWrapper requestWrapper = new RequestWrapper(httpRequest);
                String body = requestWrapper.getBody();
                if (body != null && !body.isEmpty()) {
                    logger.info("Request Body: {}", body);
                }

                ContentCachingResponseWrapper responseWrapper = new ContentCachingResponseWrapper(httpResponse);

                chain.doFilter(requestWrapper, responseWrapper);

                responseWrapper.writeToOriginalResponse();

                long endTime = System.currentTimeMillis();
                long executeTime = endTime - startTime;
                int status = httpResponse.getStatus();

                String responseContent = responseWrapper.getContent();
                if (responseContent.length() > 2000) {
                    responseContent = responseContent.substring(0, 2000) + "... [truncated]";
                }

                logger.info("====== API Response ======");
                logger.info("URL: {} {}", httpMethod, requestUri);
                logger.info("Status: {}", status);
                logger.info("Execute Time: {} ms", executeTime);
                logger.info("Response Body: {}", responseContent);
                logger.info("==========================\n");

            } catch (Exception e) {
                logger.error("====== API Request Error ======");
                logger.error("URL: {} {}", httpMethod, requestUri);
                logger.error("Exception: {}", e.getMessage(), e);
                logger.error("================================\n");
                chain.doFilter(httpRequest, httpResponse);
            }
        } else {
            chain.doFilter(request, response);
        }
    }
}

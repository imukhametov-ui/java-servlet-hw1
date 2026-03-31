package org.example;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.ZoneId;

@WebFilter("/time")
public class TimezoneValidateFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {

        String timezone = request.getParameter("timezone");

        if (timezone != null && !timezone.isEmpty()) {
            timezone = timezone.replace(" ", "+");
            try {
                ZoneId.of(timezone);
            } catch (Exception e) {
                HttpServletResponse resp = (HttpServletResponse) response;
                resp.setStatus(400);
                resp.setContentType("text/html");
                resp.getWriter().write("Invalid timezone");
                return;
            }
        }

        chain.doFilter(request, response);
    }
}


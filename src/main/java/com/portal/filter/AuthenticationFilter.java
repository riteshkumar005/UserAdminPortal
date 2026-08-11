package com.portal.filter;


import com.portal.entity.User;


import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter(
        urlPatterns = {
                "/dashboard.jsp",
                "/user",
                "/dashboard"
        }
)
public class AuthenticationFilter implements Filter {


    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {


        HttpServletRequest httpRequest =
                (HttpServletRequest) request;

        HttpServletResponse httpResponse =
                (HttpServletResponse) response;


        HttpSession session =
                httpRequest.getSession(false);


        User user = null;


        if (session != null) {

            user = (User) session.getAttribute("loggedUser");

        }


        if (user == null) {

            // User not authenticated
            httpResponse.sendRedirect(
                    httpRequest.getContextPath()
                            + "/login.jsp"
            );

        } else {

            // User authenticated
            chain.doFilter(
                    request,
                    response
            );
        }
    }
}
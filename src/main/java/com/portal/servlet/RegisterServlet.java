
package com.portal.servlet;

import com.portal.dto.UserDTO;
import com.portal.service.UserService;
import com.portal.service.UserServiceImpl;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private UserService userService;

    @Override
    public void init() throws ServletException {
        userService = new UserServiceImpl();
    }

    // Open registration page
    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/register.jsp")
                .forward(request, response);
    }

    // Handle registration form
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Get values from register.jsp
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        try {

            // Create UserDTO
            UserDTO userDTO = UserDTO.builder()
                    .firstName(firstName)
                    .lastName(lastName)
                    .email(email)
                    .password(password)
                    .role(role)
                    .build();

            // Register user
            UserDTO registeredUser = userService.register(userDTO);

            // Registration successful
            request.setAttribute(
                    "success",
                    "Registration successful. Please login."
            );

            request.getRequestDispatcher("/login.jsp")
                    .forward(request, response);

        } catch (RuntimeException e) {

            // Registration failed
            request.setAttribute(
                    "error",
                    e.getMessage()
            );

            request.getRequestDispatcher("/register.jsp")
                    .forward(request, response);
        }
    }
}


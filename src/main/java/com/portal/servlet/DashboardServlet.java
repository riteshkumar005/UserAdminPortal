package com.portal.servlet;

import com.portal.dto.UserDTO;
import com.portal.service.UserService;
import com.portal.service.UserServiceImpl;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

	private UserService userService;

	@Override
	public void init() throws ServletException {

		userService = new UserServiceImpl();

	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("loggedUser") == null) {

			response.sendRedirect(request.getContextPath() + "/login.jsp");

			return;
		}

		// Get all users for dashboard table

		List<UserDTO> users = userService.findAll();

		request.setAttribute("users", users);

		// Forward to dashboard page

		request.getRequestDispatcher("/dashboard.jsp").forward(request, response);

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException,ServletException {

		doGet(request, response);
		

	}

}
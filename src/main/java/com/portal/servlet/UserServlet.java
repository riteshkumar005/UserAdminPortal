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

@WebServlet("/user")
public class UserServlet extends HttpServlet {

	private UserService userService;

	@Override
	public void init() throws ServletException {

		userService = new UserServiceImpl();

	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");

		if (action == null) {

			action = "list";

		}

		switch (action) {

		case "delete":

			deleteUser(request, response);

			break;

		case "edit":

			editUser(request, response);

			break;

		case "search":

			searchUser(request, response);

			break;

		default:

			listUsers(request, response);

		}

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");

		if ("save".equals(action)) {

			saveUser(request, response);

		}

		else if ("update".equals(action)) {

			updateUser(request, response);

		}

		else {

			response.sendRedirect(request.getContextPath() + "/dashboard");

		}

	}

	private void listUsers(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		List<UserDTO> users = userService.findAll();

		request.setAttribute("users", users);

		request.getRequestDispatcher("/dashboard.jsp").forward(request, response);

	}

	private void saveUser(HttpServletRequest request, HttpServletResponse response) throws IOException {

		UserDTO userDTO = UserDTO.builder()

				.firstName(request.getParameter("firstName"))

				.lastName(request.getParameter("lastName"))

				.email(request.getParameter("email"))

				.password(request.getParameter("password"))

				.role(request.getParameter("role"))

				.build();

		userService.register(userDTO);

		response.sendRedirect(request.getContextPath() + "/dashboard");

	}

	
	
	

	
	
	
	
	
	private void updateUser(HttpServletRequest request, HttpServletResponse response) throws IOException {

		UserDTO userDTO = UserDTO.builder()

				.id(Long.parseLong(request.getParameter("id")))

				.firstName(request.getParameter("firstName"))

				.lastName(request.getParameter("lastName"))

				.email(request.getParameter("email"))

				.role(request.getParameter("role"))

				.build();

		userService.update(userDTO);

		response.sendRedirect(request.getContextPath() + "/dashboard");

	}

	private void deleteUser(HttpServletRequest request, HttpServletResponse response) throws IOException {

		Long id = Long.parseLong(request.getParameter("id"));

		userService.delete(id);

		response.sendRedirect(request.getContextPath() + "/dashboard");

	}

	private void editUser(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		Long id = Long.parseLong(request.getParameter("id"));

		UserDTO user = userService.findById(id).orElse(null);

		request.setAttribute("editUser", user);

		request.getRequestDispatcher("/dashboard.jsp").forward(request, response);

	}

	private void searchUser(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String keyword = request.getParameter("keyword");

		List<UserDTO> users = userService.search(keyword);

		request.setAttribute("users", users);

		request.getRequestDispatcher("/dashboard.jsp").forward(request, response);

	}

}
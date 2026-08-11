package com.portal.service;

import com.portal.dao.UserDAO;
import com.portal.dao.UserDAOImpl;
import com.portal.dto.LoginDTO;
import com.portal.dto.UserDTO;
import com.portal.entity.User;
import com.portal.util.BCryptUtil;
import com.portal.validation.UserValidator;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class UserServiceImpl implements UserService {

	private final UserDAO userDAO;

	// Default constructor

	public UserServiceImpl() {

		this.userDAO = new UserDAOImpl();

	}

	// Constructor for dependency injection/testing

	public UserServiceImpl(UserDAO userDAO) {

		this.userDAO = userDAO;

	}

	@Override
	public UserDTO register(UserDTO userDTO) {

		if (!UserValidator.isValidUser(userDTO)) {

			throw new RuntimeException("Invalid user details");

		}

		if (userDAO.existsByEmail(userDTO.getEmail())) {

			throw new RuntimeException("Email already registered");

		}

		User user = User.builder()

				.firstName(userDTO.getFirstName())

				.lastName(userDTO.getLastName())

				.email(userDTO.getEmail())

				.password(BCryptUtil.hashPassword(userDTO.getPassword()))

				.role(userDTO.getRole() == null ? "USER" : userDTO.getRole())

				.build();

		User savedUser = userDAO.save(user);

		return convertToDTO(savedUser);

	}

	@Override
	public User login(LoginDTO loginDTO) {

		Optional<User> optionalUser = userDAO.findByEmail(loginDTO.getEmail());

		if (optionalUser.isEmpty()) {

			return null;

		}

		User user = optionalUser.get();

		boolean passwordMatch = BCryptUtil.checkPassword(

				loginDTO.getPassword(),

				user.getPassword()

		);

		if (passwordMatch) {

			return user;

		}

		return null;

	}

	@Override
	public Optional<UserDTO> findById(Long id) {

		return userDAO.findById(id)

				.map(this::convertToDTO);

	}

	@Override
	public Optional<UserDTO> findByEmail(String email) {

		return userDAO.findByEmail(email)

				.map(this::convertToDTO);

	}

	@Override
	public List<UserDTO> findAll() {

		return userDAO.findAll()

				.stream()

				.map(this::convertToDTO)

				.collect(Collectors.toList());

	}

	@Override
	public List<UserDTO> search(String keyword) {

		return userDAO.search(keyword)

				.stream()

				.map(this::convertToDTO)

				.collect(Collectors.toList());

	}

	@Override
	public UserDTO update(UserDTO userDTO) {

		User user = User.builder()

				.id(userDTO.getId())

				.firstName(userDTO.getFirstName())

				.lastName(userDTO.getLastName())

				.email(userDTO.getEmail())

				.role(userDTO.getRole())

				.build();

		User updatedUser = userDAO.update(user);

		return convertToDTO(updatedUser);

	}

	@Override
	public boolean delete(Long id) {

		return userDAO.delete(id);

	}

	@Override
	public boolean existsByEmail(String email) {

		return userDAO.existsByEmail(email);

	}

	private UserDTO convertToDTO(User user) {

		return UserDTO.builder()

				.id(user.getId())

				.firstName(user.getFirstName())

				.lastName(user.getLastName())

				.email(user.getEmail())

				.role(user.getRole())

				.build();

	}

}
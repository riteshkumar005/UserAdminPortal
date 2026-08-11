
package com.portal.validation;

import java.util.ArrayList;
import java.util.List;

import com.portal.dto.UserDTO;

public class UserValidator {

    public static List<String> validate(
            String firstName,
            String lastName,
            String email,
            String password) {

        List<String> errors = new ArrayList<>();

        // First Name
        if (firstName == null || firstName.trim().isEmpty()) {
            errors.add("First Name Required");
        }

        // Last Name
        if (lastName == null || lastName.trim().isEmpty()) {
            errors.add("Last Name Required");
        }

        // Email
        if (email == null || email.trim().isEmpty() || !email.contains("@")) {
            errors.add("Invalid Email");
        }

        // Password
        if (password == null || password.length() < 8) {
            errors.add("Minimum 8 Characters Password");
        }

        return errors;
    }

    public static boolean isValidUser(UserDTO userDTO) {

        if (userDTO == null) {
            return false;
        }

        List<String> errors = validate(
                userDTO.getFirstName(),
                userDTO.getLastName(),
                userDTO.getEmail(),
                userDTO.getPassword()
        );

        return errors.isEmpty();
    }
}

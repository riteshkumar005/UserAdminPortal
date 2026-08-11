package com.portal.util;

import org.mindrot.jbcrypt.BCrypt;

public final class BCryptUtil {


    private BCryptUtil() {
        // Prevent object creation
    }



    /**
     * Encrypt plain password
     *
     * @param password raw password
     * @return BCrypt hashed password
     */
    public static String hashPassword(String password) {

        return BCrypt.hashpw(
                password,
                BCrypt.gensalt(12)
        );

    }



    /**
     * Verify password
     *
     * @param plainPassword password entered by user
     * @param hashedPassword password stored in database
     * @return true if password matches
     */
    public static boolean checkPassword(
            String plainPassword,
            String hashedPassword
    ) {


        if (plainPassword == null ||
                hashedPassword == null) {

            return false;

        }


        return BCrypt.checkpw(
                plainPassword,
                hashedPassword
        );

    }

}
package service;

import dao.LoginDAO;

public class LoginService {

    LoginDAO dao = new LoginDAO();

    public boolean login(String username, String password) {

        if (username.trim().isEmpty()) {
            System.out.println("Username cannot be empty!");
            return false;
        }

        if (password.trim().isEmpty()) {
            System.out.println("Password cannot be empty!");
            return false;
        }

        return dao.login(username, password);
    }
}
/**
 * @file LoginMenu.java
 * @brief This file contains the LoginMenu class responsible for handling user authentication and registration.
 * @details The LoginMenu class provides a graphical user interface for users to log in, register, or access the admin panel. It manages user data through serialization and interacts with other managers like SongManager, PlaylistManager, and AdminMenu.
 */
package com.valarmorghulis.music;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

/**
 * @class LoginMenu
 * @brief Provides a graphical user interface for user login, registration, and admin access.
 * @details This class extends {@link JFrame} and allows users to log in with existing credentials, register new accounts, or access the admin panel. It handles user data storage and retrieval using serialization.
 */
public class LoginMenu extends JFrame {
    /**
     * @brief The file path where user information is stored.
     */
    private static final String USER_FILE = "UserInfo.bin";
    
    /**
     * @brief The predefined admin username.
     */
    private static final String ADMIN_USERNAME = "admin";
    
    /**
     * @brief The predefined admin password.
     */
    private static final String ADMIN_PASSWORD = "1234";

    /**
     * @brief The entry point of the application. Initializes the LoginMenu.
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        new LoginMenu();
    }

    /**
     * @brief Constructs the LoginMenu GUI.
     */
    public LoginMenu() {
        getContentPane().setBackground(Color.BLACK);
        setTitle("Login Menu");
        setSize(675, 468);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton loginButton = new JButton("Login");
        loginButton.setFont(new Font("Bookman Old Style", Font.BOLD, 20));
        loginButton.setBackground(new Color(216, 191, 216));
        loginButton.setBorderPainted(false);
        loginButton.setBounds(30, 298, 189, 49);
        loginButton.addActionListener(e -> login());

        JButton registerButton = new JButton("Register");
        registerButton.setFont(new Font("Bookman Old Style", Font.BOLD, 20));
        registerButton.setBackground(new Color(216, 191, 216));
        registerButton.setBorderPainted(false);
        registerButton.setBounds(240, 298, 189, 49);
        registerButton.addActionListener(e -> register());

        JButton adminLoginButton = new JButton("Admin Login");
        adminLoginButton.setFont(new Font("Bookman Old Style", Font.BOLD, 20));
        adminLoginButton.setBackground(new Color(216, 191, 216));
        adminLoginButton.setBorderPainted(false);
        adminLoginButton.setBounds(450, 298, 189, 49);
        adminLoginButton.addActionListener(e -> adminLogin());

        JButton exitButton = new JButton("Exit");
        exitButton.setFont(new Font("Bookman Old Style", Font.BOLD, 20));
        exitButton.setBackground(new Color(204, 153, 153));
        exitButton.setBorderPainted(false);
        exitButton.setBounds(265, 365, 140, 38);
        exitButton.addActionListener(e -> System.exit(0));
        getContentPane().setLayout(null);

        getContentPane().add(loginButton);
        getContentPane().add(registerButton);
        getContentPane().add(adminLoginButton);
        getContentPane().add(exitButton);
        
        JLabel lblNewLabel = new JLabel();
        lblNewLabel.setBackground(new Color(255, 204, 153));
        lblNewLabel.setIcon(new ImageIcon(getClass().getResource("/assets/logoOnly.JPG")));
        lblNewLabel.setBounds(106, -16, 430, 325);
        getContentPane().add(lblNewLabel);

        setVisible(true);
    }

    /**
     * @brief Handles the user login process.
     * @details Prompts the user for username and password, validates the credentials, and navigates to the post-login menu upon successful authentication.
     */
    private void login() {
        String username = JOptionPane.showInputDialog(this, "Enter Username:");
        String password = JOptionPane.showInputDialog(this, "Enter Password:");

        if (username == null || password == null || username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username and password cannot be empty!");
            return;
        }

        if (checkUser(username, password)) {
            JOptionPane.showMessageDialog(this, "Login Successful! Welcome, " + username);
            SongManager songManager = new SongManager();
            PlaylistManager playlistManager = new PlaylistManager();
            new PostLoginMenu(songManager, playlistManager); // Kullanıcı giriş sonrası menüsü
            dispose(); // Giriş menüsünü kapat
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password.");
        }
    }

    /**
     * @brief Handles the user registration process.
     * @details Prompts the user for a new username and password, validates the input, and saves the new user information if valid.
     */
    private void register() {
        String username = JOptionPane.showInputDialog(this, "Enter Username:");
        String password = JOptionPane.showInputDialog(this, "Enter Password:");

        if (username == null || password == null || username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username and password cannot be empty!");
            return;
        }

        if (saveUser(new User(username, password))) {
            JOptionPane.showMessageDialog(this, "Registration Successful!");
        } else {
            JOptionPane.showMessageDialog(this, "Error: Could not register user.");
        }
    }

    /**
     * @brief Handles the admin login process.
     * @details Prompts the admin for username and password, validates the credentials, and navigates to the admin menu upon successful authentication.
     */
    private void adminLogin() {
        String username = JOptionPane.showInputDialog(this, "Enter Admin Username:");
        String password = JOptionPane.showInputDialog(this, "Enter Admin Password:");

        if (ADMIN_USERNAME.equals(username) && ADMIN_PASSWORD.equals(password)) {
            JOptionPane.showMessageDialog(this, "Admin Login Successful!");
            GenreManager genreManager = new GenreManager();
            ArtistManager artistManager = new ArtistManager();
            SongManager songManager = new SongManager();
            PlaylistManager playlistManager = new PlaylistManager();

            // AdminMenu'yu başlatmak için yönetici sınıflarını ilet
            new AdminMenu(genreManager, artistManager, songManager, playlistManager); // Mevcut programı çalıştır
            dispose(); // Giriş menüsünü kapat
        } else {
            JOptionPane.showMessageDialog(this, "Invalid admin credentials.");
        }
    }

    /**
     * @brief Saves a new user to the user information file.
     * @param user The {@link User} object containing the username and password.
     * @return {@code true} if the user was saved successfully; {@code false} otherwise.
     */
    private boolean saveUser(User user) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(USER_FILE, true))) {
            ArrayList<User> users = loadUsers();
            users.add(user);
            try (ObjectOutputStream newOos = new ObjectOutputStream(new FileOutputStream(USER_FILE))) {
                newOos.writeObject(users);
            }
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * @brief Checks if the provided username and password match an existing user.
     * @param username The username to validate.
     * @param password The password to validate.
     * @return {@code true} if the credentials are valid; {@code false} otherwise.
     */
    private boolean checkUser(String username, String password) {
        ArrayList<User> users = loadUsers();
        for (User user : users) {
            if (user.username.equals(username) && user.password.equals(password)) {
                return true;
            }
        }
        return false;
    }

    /**
     * @brief Loads the list of users from the user information file.
     * @return An {@link ArrayList} of {@link User} objects. Returns an empty list if the file does not exist or an error occurs.
     */
    private ArrayList<User> loadUsers() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(USER_FILE))) {
            return (ArrayList<User>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}

/**
 * @class User
 * @brief Represents a user with a username and password.
 * @details This class implements {@link Serializable} to allow user objects to be serialized and saved to a file.
 */
class User implements Serializable {
    /**
     * @brief The username of the user.
     */
    String username;
    
    /**
     * @brief The password of the user.
     */
    String password;

    /**
     * @brief Constructs a new {@link User} with the specified username and password.
     * @param username The username of the user.
     * @param password The password of the user.
     */
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }
}

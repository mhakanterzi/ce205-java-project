/**
 * @file GenreManagerGUI.java
 * @brief This file contains the GenreManagerGUI class responsible for the graphical user interface of genre management.
 * @details The GenreManagerGUI class provides a user interface for managing music genres, including adding, editing, and deleting genres.
 */
package com.valarmorghulis.music;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.Collection;
import javax.swing.*;
import java.awt.Color;
import java.awt.Font;

/**
 * @class GenreManagerGUI
 * @brief Provides a graphical user interface for managing music genres.
 * @details This class extends {@link JFrame} and offers functionalities to add, edit, delete, and display music genres using {@link GenreManager}. It utilizes Swing components to create an interactive UI.
 */
class GenreManagerGUI extends JFrame {
    /**
     * @brief Instance of GenreManager to handle genre operations.
     */
    private GenreManager genreManager;
    
    /**
     * @brief JList component to display the list of genres.
     */
    private JList<Genre> genreJList;
    
    /**
     * @brief Model for the JList to manage genre data.
     */
    private DefaultListModel<Genre> listModel;

    /**
     * @brief Constructs the GenreManagerGUI with the specified GenreManager.
     * @param genreManager The GenreManager instance to manage genre data.
     */
    public GenreManagerGUI(GenreManager genreManager) {
        getContentPane().setBackground(Color.BLACK);
        this.genreManager = genreManager;
        setTitle("Manage Genres");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Liste Modeli ve JList
        listModel = new DefaultListModel<>();
        genreJList = new JList<>(listModel);
        genreJList.setForeground(Color.WHITE);
        genreJList.setBackground(Color.BLACK);
        genreJList.setFont(new Font("Tahoma", Font.PLAIN, 13));
        genreJList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        loadGenres();
        getContentPane().setLayout(null);

        JScrollPane scrollPane = new JScrollPane(genreJList);
        scrollPane.setBackground(new Color(216, 191, 216));
        scrollPane.setBounds(10, 11, 108, 339);
        getContentPane().add(scrollPane);

        // Sağ panel: Tür işlemleri
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.BLACK);
        buttonPanel.setBounds(120, 11, 149, 211);

        JButton addButton = new JButton("Add Genre");
        addButton.setBorderPainted(false);
        addButton.setBackground(new Color(216, 191, 216));
        addButton.setBounds(25, 11, 110, 50);
        addButton.addActionListener(e -> addGenre());

        JButton editButton = new JButton("Edit Genre");
        editButton.setBorderPainted(false);
        editButton.setBackground(new Color(216, 191, 216));
        editButton.setBounds(25, 76, 110, 50);
        editButton.addActionListener(e -> editGenre());

        JButton deleteButton = new JButton("Delete Genre");
        deleteButton.setBorderPainted(false);
        deleteButton.setBackground(new Color(216, 191, 216));
        deleteButton.setBounds(25, 137, 110, 50);
        deleteButton.addActionListener(e -> deleteGenre());
        buttonPanel.setLayout(null);

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        getContentPane().add(buttonPanel);
        
        JLabel lblNewLabel = new JLabel();
        lblNewLabel.setIcon(new ImageIcon(getClass().getResource("/assets/genre.png")));
        lblNewLabel.setBounds(47, 200, 230, 198);
        getContentPane().add(lblNewLabel);

        setVisible(true);
    }

    /**
     * @brief Loads all genres from the GenreManager and populates the JList.
     */
    private void loadGenres() {
        Collection<Genre> genres = genreManager.getAllGenres();
        listModel.clear();
        for (Genre genre : genres) {
            listModel.addElement(genre);
        }
    }

    /**
     * @brief Opens a dialog to add a new genre and updates the genre list upon successful addition.
     */
    private void addGenre() {
        JTextField nameField = new JTextField();

        Object[] message = {
            "Genre Name:", nameField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add New Genre", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String name = nameField.getText().trim();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Genre name must be filled.");
                return;
            }

            if (genreManager.addGenre(name)) {
                listModel.addElement(new Genre(name));
                JOptionPane.showMessageDialog(this, "Genre added successfully.");
            } else {
                JOptionPane.showMessageDialog(this, "Genre already exists or invalid name.");
            }
        }
    }

    /**
     * @brief Opens a dialog to edit the selected genre and updates the genre list upon successful update.
     */
    private void editGenre() {
        Genre selectedGenre = genreJList.getSelectedValue();
        if (selectedGenre == null) {
            JOptionPane.showMessageDialog(this, "Please select a genre to edit.");
            return;
        }

        JTextField nameField = new JTextField(selectedGenre.getGenreName());

        Object[] message = {
            "Genre Name:", nameField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Edit Genre", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String newName = nameField.getText().trim();

            if (newName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Genre name must be filled.");
                return;
            }

            if (genreManager.updateGenre(selectedGenre.getGenreName(), newName)) {
                listModel.setElementAt(new Genre(newName), genreJList.getSelectedIndex());
                JOptionPane.showMessageDialog(this, "Genre updated successfully.");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update genre. A name conflict might exist.");
            }
        }
    }

    /**
     * @brief Deletes the selected genre after user confirmation and updates the genre list upon successful deletion.
     */
    private void deleteGenre() {
        Genre selectedGenre = genreJList.getSelectedValue();
        if (selectedGenre == null) {
            JOptionPane.showMessageDialog(this, "Please select a genre to delete.");
            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete the genre: " + selectedGenre.getGenreName() + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirmation == JOptionPane.YES_OPTION) {
            if (genreManager.removeGenre(selectedGenre.getGenreName())) {
                listModel.removeElement(selectedGenre);
                JOptionPane.showMessageDialog(this, "Genre deleted successfully.");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete genre.");
            }
        }
    }
}

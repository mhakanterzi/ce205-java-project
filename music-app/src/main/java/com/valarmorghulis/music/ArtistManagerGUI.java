package com.valarmorghulis.music;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.Collection;
import javax.swing.*;
import java.awt.Color;
import java.awt.Font;

/**
 * @class ArtistManagerGUI
 * @brief Provides a graphical user interface for managing artists.
 *
 * @details This class extends JFrame and offers a user interface for administrators
 * to add, edit, and delete artists. It displays a list of artists and includes buttons
 * for various management actions. The GUI interacts with the ArtistManager to perform
 * operations on the underlying data.
 */
class ArtistManagerGUI extends JFrame {
    /**
     * @brief Manages artist-related operations.
     */
    private ArtistManager artistManager;

    /**
     * @brief The JList component that displays the list of artists.
     */
    private JList<Artist> artistJList;

    /**
     * @brief The model for the JList that holds artist data.
     */
    private DefaultListModel<Artist> listModel;

    /**
     * @brief Constructor for the ArtistManagerGUI class.
     *
     * @param artistManager The manager responsible for artist operations.
     */
    public ArtistManagerGUI(ArtistManager artistManager) {
        getContentPane().setBackground(Color.BLACK);
        this.artistManager = artistManager;
        setTitle("Manage Artists");
        setSize(537, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        /**
         * @brief Initializes the list model and JList for displaying artists.
         */
        listModel = new DefaultListModel<>();
        artistJList = new JList<>(listModel);
        artistJList.setFont(new Font("Tahoma", Font.PLAIN, 14));
        artistJList.setForeground(Color.WHITE);
        artistJList.setBackground(Color.BLACK);
        artistJList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        loadArtists();
        getContentPane().setLayout(null);

        /**
         * @brief Adds a scroll pane to the JList for better navigation.
         */
        JScrollPane scrollPane = new JScrollPane(artistJList);
        scrollPane.setBackground(new Color(216, 191, 216));
        scrollPane.setBounds(10, 11, 93, 339);
        getContentPane().add(scrollPane);

        /**
         * @brief Panel containing buttons for artist management operations.
         */
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.BLACK);
        buttonPanel.setBounds(105, 260, 415, 90);

        /**
         * @brief Button to add a new artist.
         */
        JButton addButton = new JButton("Add Artist");
        addButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        addButton.setBackground(new Color(216, 191, 216));
        addButton.setBorderPainted(false);
        addButton.setBounds(10, 11, 123, 62);
        addButton.addActionListener(e -> addArtist());

        /**
         * @brief Button to edit an existing artist.
         */
        JButton editButton = new JButton("Edit Artist");
        editButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        editButton.setBorderPainted(false);
        editButton.setBackground(new Color(216, 191, 216));
        editButton.setBounds(145, 11, 123, 62);
        editButton.addActionListener(e -> editArtist());

        /**
         * @brief Button to delete an existing artist.
         */
        JButton deleteButton = new JButton("Delete Artist");
        deleteButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        deleteButton.setBorderPainted(false);
        deleteButton.setBackground(new Color(216, 191, 216));
        deleteButton.setBounds(280, 11, 125, 62);
        deleteButton.addActionListener(e -> deleteArtist());
        buttonPanel.setLayout(null);

        // Adding buttons to the button panel
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        getContentPane().add(buttonPanel);
        
        /**
         * @brief Label to display an image/icon related to artist management.
         */
        JLabel lblNewLabel = new JLabel();
        lblNewLabel.setIcon(new ImageIcon(getClass().getResource("/assets/artist.png")));
        lblNewLabel.setBounds(83, 11, 445, 265);
        getContentPane().add(lblNewLabel);

        setVisible(true);
    }

    /**
     * @brief Loads all artists from the ArtistManager into the JList.
     *
     * @details This method retrieves all artists from the ArtistManager and populates
     * the list model, which in turn updates the JList displayed in the GUI.
     */
    private void loadArtists() {
        Collection<Artist> artists = artistManager.getAllArtists();
        listModel.clear();
        for (Artist artist : artists) {
            listModel.addElement(artist);
        }
    }

    /**
     * @brief Handles the action of adding a new artist through the GUI.
     *
     * @details This method displays a dialog for entering the artist's name. If the input
     * is valid and the artist is successfully added to the ArtistManager, the new artist
     * is also added to the JList.
     */
    private void addArtist() {
        JTextField nameField = new JTextField();

        Object[] message = {
            "Artist Name:", nameField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add New Artist", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String name = nameField.getText().trim();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Artist name must be filled.");
                return;
            }

            if (artistManager.addArtist(name)) {
                listModel.addElement(new Artist(name));
                JOptionPane.showMessageDialog(this, "Artist added successfully.");
            } else {
                JOptionPane.showMessageDialog(this, "Artist already exists or invalid name.");
            }
        }
    }

    /**
     * @brief Handles the action of editing an existing artist through the GUI.
     *
     * @details This method allows the user to select an artist from the JList and edit
     * their name. It updates the ArtistManager and refreshes the JList to reflect the changes.
     */
    private void editArtist() {
        Artist selectedArtist = artistJList.getSelectedValue();
        if (selectedArtist == null) {
            JOptionPane.showMessageDialog(this, "Please select an artist to edit.");
            return;
        }

        JTextField nameField = new JTextField(selectedArtist.getArtistName());

        Object[] message = {
            "Artist Name:", nameField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Edit Artist", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String newName = nameField.getText().trim();

            if (newName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Artist name must be filled.");
                return;
            }

            if (artistManager.updateArtist(selectedArtist.getArtistName(), newName)) {
                listModel.setElementAt(new Artist(newName), artistJList.getSelectedIndex());
                JOptionPane.showMessageDialog(this, "Artist updated successfully.");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update artist. A name conflict might exist.");
            }
        }
    }

    /**
     * @brief Handles the action of deleting an existing artist through the GUI.
     *
     * @details This method allows the user to select an artist from the JList and delete
     * them after confirmation. It updates the ArtistManager and removes the artist from the JList.
     */
    private void deleteArtist() {
        Artist selectedArtist = artistJList.getSelectedValue();
        if (selectedArtist == null) {
            JOptionPane.showMessageDialog(this, "Please select an artist to delete.");
            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete the artist: " + selectedArtist.getArtistName() + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirmation == JOptionPane.YES_OPTION) {
            if (artistManager.removeArtist(selectedArtist.getArtistName())) {
                listModel.removeElement(selectedArtist);
                JOptionPane.showMessageDialog(this, "Artist deleted successfully.");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete artist.");
            }
        }
    }
}

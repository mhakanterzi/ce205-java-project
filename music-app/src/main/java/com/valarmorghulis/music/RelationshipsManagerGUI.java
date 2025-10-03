/**
 * @file RelationshipsManagerGUI.java
 * @brief This file contains the RelationshipsManagerGUI class responsible for managing artist collaborations.
 * @details The RelationshipsManagerGUI class provides a graphical user interface for adding and removing collaborations between artists. It interacts with the {@link ArtistManager} class to handle collaboration data and ensures proper management of artist relationships.
 */
package com.valarmorghulis.music;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.Collection;

import javax.swing.*;
import java.awt.Color;
import java.awt.Font;

/**
 * @class RelationshipsManagerGUI
 * @brief Provides a graphical user interface for managing collaborations between artists.
 * @details This class extends {@link JFrame} and allows users to select two artists from separate lists to add or remove collaborations. It utilizes {@link ArtistManager} to handle the underlying collaboration logic and ensures that an artist cannot collaborate with themselves.
 */
class RelationshipsManagerGUI extends JFrame {
    /**
     * @brief Instance of {@link ArtistManager} to handle artist operations.
     */
    private ArtistManager artistManager;
    
    /**
     * @brief JList component to display the first list of artists.
     */
    private JList<Artist> artistJList1;
    
    /**
     * @brief JList component to display the second list of artists.
     */
    private JList<Artist> artistJList2;
    
    /**
     * @brief Model for the first JList to manage artist data.
     */
    private DefaultListModel<Artist> listModel1;
    
    /**
     * @brief Model for the second JList to manage artist data.
     */
    private DefaultListModel<Artist> listModel2;

    /**
     * @brief Constructs the RelationshipsManagerGUI with the specified ArtistManager.
     * @param artistManager The {@link ArtistManager} instance to manage artists and their collaborations.
     */
    public RelationshipsManagerGUI(ArtistManager artistManager) {
        this.artistManager = artistManager;
        setTitle("Manage Artist Collaborations");
        setSize(469, 426);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new BorderLayout());

        // Sanatçı Listeleri
        listModel1 = new DefaultListModel<>();
        artistJList1 = new JList<>(listModel1);
        artistJList1.setForeground(Color.WHITE);
        artistJList1.setFont(new Font("Tahoma", Font.PLAIN, 14));
        artistJList1.setBackground(Color.BLACK);
        artistJList1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        loadArtists(listModel1);

        listModel2 = new DefaultListModel<>();
        artistJList2 = new JList<>(listModel2);
        artistJList2.setForeground(Color.WHITE);
        artistJList2.setFont(new Font("Tahoma", Font.PLAIN, 14));
        artistJList2.setBackground(Color.BLACK);
        artistJList2.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        loadArtists(listModel2);

        JPanel listsPanel = new JPanel();
        listsPanel.setBackground(Color.BLACK);
        listsPanel.setLayout(null);
        JScrollPane scrollPane = new JScrollPane(artistJList1);
        scrollPane.setBackground(new Color(216, 191, 216));
        scrollPane.setBounds(10, 11, 209, 305);
        listsPanel.add(scrollPane);
        JScrollPane scrollPane_1 = new JScrollPane(artistJList2);
        scrollPane_1.setBounds(234, 11, 209, 305);
        scrollPane_1.setBackground(new Color(216, 191, 216));
        listsPanel.add(scrollPane_1);

        getContentPane().add(listsPanel, BorderLayout.CENTER);

        // Buton Paneli
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBounds(0, 327, 445, 62);
        buttonPanel.setBackground(Color.BLACK);
        listsPanel.add(buttonPanel);
        buttonPanel.setBorder(null);
        
        JButton addCollabButton = new JButton("Add Collaboration");
        addCollabButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        addCollabButton.setBorderPainted(false);
        addCollabButton.setBackground(new Color(216, 191, 216));
        addCollabButton.setBounds(10, 0, 209, 51);
        addCollabButton.addActionListener(e -> addCollaboration());

        JButton removeCollabButton = new JButton("Remove Collaboration");
        removeCollabButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        removeCollabButton.setBackground(new Color(216, 191, 216));
        removeCollabButton.setBorderPainted(false);
        removeCollabButton.setBounds(234, 0, 209, 51);
        removeCollabButton.addActionListener(e -> removeCollaboration());
        buttonPanel.setLayout(null);

        buttonPanel.add(addCollabButton);
        buttonPanel.add(removeCollabButton);

        setVisible(true);
    }

    /**
     * @brief Loads all artists from the {@link ArtistManager} and populates the specified list model.
     * @param listModel The {@link DefaultListModel} to be populated with artist data.
     */
    private void loadArtists(DefaultListModel<Artist> listModel) {
        Collection<Artist> artists = artistManager.getAllArtists();
        listModel.clear();
        artists.forEach(listModel::addElement);
    }

    /**
     * @brief Adds a collaboration between two selected artists.
     * @details This method retrieves the selected artists from both JLists, validates the selection, and attempts to add a collaboration using {@link ArtistManager#addCollaboration(String, String)}. It provides feedback to the user based on the success of the operation.
     */
    private void addCollaboration() {
        Artist artist1 = artistJList1.getSelectedValue();
        Artist artist2 = artistJList2.getSelectedValue();

        if (artist1 == null || artist2 == null) {
            JOptionPane.showMessageDialog(this, "Please select two artists to collaborate.");
            return;
        }

        if (artist1.equals(artist2)) {
            JOptionPane.showMessageDialog(this, "An artist cannot collaborate with themselves.");
            return;
        }

        boolean success = artistManager.addCollaboration(artist1.getArtistName(), artist2.getArtistName());
        if (success) {
            JOptionPane.showMessageDialog(this, "Collaboration added successfully.");
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add collaboration. They might already be collaborators.");
        }
    }

    /**
     * @brief Removes a collaboration between two selected artists.
     * @details This method retrieves the selected artists from both JLists, validates the selection, and attempts to remove a collaboration using {@link ArtistManager#removeCollaboration(String, String)}. It provides feedback to the user based on the success of the operation.
     */
    private void removeCollaboration() {
        Artist artist1 = artistJList1.getSelectedValue();
        Artist artist2 = artistJList2.getSelectedValue();

        if (artist1 == null || artist2 == null) {
            JOptionPane.showMessageDialog(this, "Please select two artists to remove collaboration.");
            return;
        }

        if (artist1.equals(artist2)) {
            JOptionPane.showMessageDialog(this, "An artist cannot remove collaboration with themselves.");
            return;
        }

        boolean success = artistManager.removeCollaboration(artist1.getArtistName(), artist2.getArtistName());
        if (success) {
            JOptionPane.showMessageDialog(this, "Collaboration removed successfully.");
        } else {
            JOptionPane.showMessageDialog(this, "Failed to remove collaboration. They might not be collaborators.");
        }
    }
}

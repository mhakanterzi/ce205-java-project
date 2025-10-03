/**
 * @file SongManagerGUI.java
 * @brief This file contains the SongManagerGUI class responsible for managing songs through a graphical user interface.
 * @details The SongManagerGUI class provides a user interface for adding, editing, deleting, compressing, and decompressing songs. It interacts with the {@link SongManager}, {@link ArtistManager}, and {@link GenreManager} classes to perform song-related operations and manage associated artists and genres.
 */
package com.valarmorghulis.music;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.util.Collection;

import javax.swing.*;
import java.awt.Color;
import java.awt.Font;

/**
 * @class SongManagerGUI
 * @brief Provides a graphical user interface for managing songs.
 * @details This class extends {@link JFrame} and allows users to add new songs, edit existing ones, delete songs, compress song names, decompress song names, and refresh the song list. It utilizes {@link SongManager} to handle song data and interacts with {@link ArtistManager} and {@link GenreManager} to manage related artist and genre information.
 */
class SongManagerGUI extends JFrame {
    /**
     * @brief Instance of {@link SongManager} to handle song-related operations.
     */
    private SongManager songManager;
    
    /**
     * @brief Instance of {@link ArtistManager} to handle artist-related operations.
     */
    private ArtistManager artistManager;
    
    /**
     * @brief Instance of {@link GenreManager} to handle genre-related operations.
     */
    private GenreManager genreManager;

    /**
     * @brief JList component to display the list of songs.
     */
    private JList<Song> songJList;
    
    /**
     * @brief Model for the JList to manage song data.
     */
    private DefaultListModel<Song> listModel;

    /**
     * @brief Constructs the SongManagerGUI with the specified SongManager, ArtistManager, and GenreManager.
     * @param songManager The {@link SongManager} instance to manage songs.
     * @param artistManager The {@link ArtistManager} instance to manage artists.
     * @param genreManager The {@link GenreManager} instance to manage genres.
     */
    public SongManagerGUI(SongManager songManager, ArtistManager artistManager, GenreManager genreManager) {
        getContentPane().setBackground(new Color(216, 191, 216));
        this.songManager = songManager;
        this.artistManager = artistManager;
        this.genreManager = genreManager;

        setTitle("Manage Songs");
        setSize(698, 491);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Liste Modeli ve JList
        listModel = new DefaultListModel<>();
        songJList = new JList<>(listModel);
        songJList.setForeground(Color.WHITE);
        songJList.setBackground(Color.BLACK);
        songJList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        loadSongs();
        getContentPane().setLayout(null);

        JScrollPane scrollPane = new JScrollPane(songJList);
        scrollPane.setBounds(10, 11, 184, 430);
        getContentPane().add(scrollPane);

        // Sağ panel: Şarkı işlemleri
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.BLACK);
        buttonPanel.setBounds(204, 0, 580, 452);

        JButton addButton = new JButton("Add Song");
        addButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        addButton.setBorderPainted(false);
        addButton.setBackground(new Color(216, 191, 216));
        addButton.setBounds(10, 300, 109, 64);
        addButton.addActionListener(e -> addSong());

        JButton editButton = new JButton("Edit Song");
        editButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        editButton.setBorderPainted(false);
        editButton.setBackground(new Color(216, 191, 216));
        editButton.setBounds(10, 377, 109, 64);
        editButton.addActionListener(e -> editSong());

        JButton deleteButton = new JButton("Delete Song");
        deleteButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        deleteButton.setBorderPainted(false);
        deleteButton.setBackground(new Color(216, 191, 216));
        deleteButton.setBounds(129, 300, 128, 64);
        deleteButton.addActionListener(e -> deleteSong());

        JButton compressButton = new JButton("Compress Song Name");
        compressButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        compressButton.setBorderPainted(false);
        compressButton.setBackground(new Color(216, 191, 216));
        compressButton.setBounds(267, 300, 201, 64);
        compressButton.addActionListener(e -> compressSongName());

        JButton decompressButton = new JButton("Decompress Song Name");
        decompressButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        decompressButton.setBorderPainted(false);
        decompressButton.setBackground(new Color(216, 191, 216));
        decompressButton.setBounds(267, 377, 201, 64);
        decompressButton.addActionListener(e -> decompressSongName());

        JButton refreshButton = new JButton("Refresh List");
        refreshButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        refreshButton.setBorderPainted(false);
        refreshButton.setBackground(new Color(216, 191, 216));
        refreshButton.setBounds(129, 377, 128, 64);
        refreshButton.addActionListener(e -> loadSongs());
        buttonPanel.setLayout(null);

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(compressButton);
        buttonPanel.add(decompressButton);
        buttonPanel.add(refreshButton);

        getContentPane().add(buttonPanel);
        
        JLabel lblNewLabel = new JLabel();
        lblNewLabel.setIcon(new ImageIcon(getClass().getResource("/assets/songs.png")));
        lblNewLabel.setBounds(36, 0, 520, 300);
        buttonPanel.add(lblNewLabel);

        setVisible(true);
    }

    /**
     * @brief Loads all songs from the {@link SongManager} and populates the JList.
     */
    private void loadSongs() {
        Collection<Song> songs = songManager.getAllSongs();
        listModel.clear();
        for (Song song : songs) {
            listModel.addElement(song);
        }
    }

    /**
     * @brief Adds a new song by prompting the user for song details.
     * @details This method retrieves available artists and genres from {@link ArtistManager} and {@link GenreManager}. It prompts the user to enter the song name and select an artist and genre. Upon successful addition, the song list is updated.
     */
    private void addSong() {
        // Sanatçı ve Tür Listelerini Al
        Collection<Artist> artists = artistManager.getAllArtists();
        Collection<Genre> genres = genreManager.getAllGenres();

        String[] artistArray = artists.stream().map(Artist::getArtistName).toArray(String[]::new);
        String[] genreArray = genres.stream().map(Genre::getGenreName).toArray(String[]::new);

        if (artistArray.length == 0) {
            JOptionPane.showMessageDialog(this, "No artists available. Please add artists first.");
            return;
        }

        if (genreArray.length == 0) {
            JOptionPane.showMessageDialog(this, "No genres available. Please add genres first.");
            return;
        }

        JComboBox<String> artistCombo = new JComboBox<>(artistArray);
        JComboBox<String> genreCombo = new JComboBox<>(genreArray);

        JTextField nameField = new JTextField();

        Object[] message = {
            "Song Name:", nameField,
            "Select Artist:", artistCombo,
            "Select Genre:", genreCombo
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add New Song", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String name = nameField.getText().trim();
            String artist = (String) artistCombo.getSelectedItem();
            String genre = (String) genreCombo.getSelectedItem();

            if (name.isEmpty() || artist == null || genre == null) {
                JOptionPane.showMessageDialog(this, "All fields must be filled.");
                return;
            }

            Song newSong = new Song(name, artist, genre);
            if (songManager.addSong(newSong)) {
                listModel.addElement(newSong);
                JOptionPane.showMessageDialog(this, "Song added successfully.");
            } else {
                JOptionPane.showMessageDialog(this, "Song already exists.");
            }
        }
    }

    /**
     * @brief Edits the selected song by allowing the user to modify its details.
     * @details This method retrieves the selected song from the JList and prompts the user to edit the song name, artist, and genre. It ensures that all fields are filled and updates the song in the {@link SongManager}. Upon successful update, the song list is refreshed.
     */
    private void editSong() {
        Song selectedSong = songJList.getSelectedValue();
        if (selectedSong == null) {
            JOptionPane.showMessageDialog(this, "Please select a song to edit.");
            return;
        }

        // Sanatçı ve Tür Listelerini Al
        Collection<Artist> artists = artistManager.getAllArtists();
        Collection<Genre> genres = genreManager.getAllGenres();

        String[] artistArray = artists.stream().map(Artist::getArtistName).toArray(String[]::new);
        String[] genreArray = genres.stream().map(Genre::getGenreName).toArray(String[]::new);

        JComboBox<String> artistCombo = new JComboBox<>(artistArray);
        artistCombo.setSelectedItem(selectedSong.getArtistName());

        JComboBox<String> genreCombo = new JComboBox<>(genreArray);
        genreCombo.setSelectedItem(selectedSong.getGenreName());

        JTextField nameField = new JTextField(selectedSong.getSongName());

        Object[] message = {
            "Song Name:", nameField,
            "Select Artist:", artistCombo,
            "Select Genre:", genreCombo
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Edit Song", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String newName = nameField.getText().trim();
            String newArtist = (String) artistCombo.getSelectedItem();
            String newGenre = (String) genreCombo.getSelectedItem();

            if (newName.isEmpty() || newArtist == null || newGenre == null) {
                JOptionPane.showMessageDialog(this, "All fields must be filled.");
                return;
            }

            Song updatedSong = new Song(newName, newArtist, newGenre);
            if (songManager.updateSong(selectedSong.getSongName(), updatedSong)) {
                listModel.setElementAt(updatedSong, songJList.getSelectedIndex());
                JOptionPane.showMessageDialog(this, "Song updated successfully.");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update song. A song with the new name might already exist.");
            }
        }
    }

    /**
     * @brief Deletes the selected song after user confirmation.
     * @details This method retrieves the selected song from the JList and prompts the user for confirmation before deleting it using {@link SongManager#removeSong(String)}. Upon successful deletion, the song list is updated.
     */
    private void deleteSong() {
        Song selectedSong = songJList.getSelectedValue();
        if (selectedSong == null) {
            JOptionPane.showMessageDialog(this, "Please select a song to delete.");
            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete the song: " + selectedSong.getSongName() + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirmation == JOptionPane.YES_OPTION) {
            if (songManager.removeSong(selectedSong.getSongName())) {
                listModel.removeElement(selectedSong);
                JOptionPane.showMessageDialog(this, "Song deleted successfully.");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete song.");
            }
        }
    }

    /**
     * @brief Compresses the name of the selected song.
     * @details This method retrieves the selected song from the JList and compresses its name using {@link SongManager#compressSongName(String)}. It displays the size of the compressed data upon successful compression.
     */
    private void compressSongName() {
        Song selectedSong = songJList.getSelectedValue();
        if (selectedSong == null) {
            JOptionPane.showMessageDialog(this, "Please select a song to compress its name.");
            return;
        }

        try {
            byte[] compressedData = songManager.compressSongName(selectedSong.getSongName());
            JOptionPane.showMessageDialog(this, "Song name compressed successfully.\nCompressed Data Size: " + compressedData.length + " bytes.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to compress song name.");
            e.printStackTrace();
        }
    }

    /**
     * @brief Decompresses the name of the selected song.
     * @details This method retrieves the selected song from the JList, compresses its name, and then decompresses it using {@link SongManager#decompressSongName(byte[])}. It displays the decompressed song name to the user.
     */
    private void decompressSongName() {
        Song selectedSong = songJList.getSelectedValue();
        if (selectedSong == null) {
            JOptionPane.showMessageDialog(this, "Please select a song to decompress its name.");
            return;
        }

        try {
            byte[] compressedData = songManager.compressSongName(selectedSong.getSongName());
            String decompressedName = songManager.decompressSongName(compressedData);
            JOptionPane.showMessageDialog(this, "Decompressed Song Name: " + decompressedName);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to decompress song name.");
            e.printStackTrace();
        }
    }
}

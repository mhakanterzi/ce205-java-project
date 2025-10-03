/**
 * @file PlaylistMenu.java
 * @brief This file contains the PlaylistMenu class responsible for managing user playlists through a graphical user interface.
 * @details The PlaylistMenu class provides a user interface for creating, editing, and deleting playlists. It interacts with the {@link PlaylistManager} and {@link SongManager} classes to perform playlist operations and manage songs within playlists.
 */
package com.valarmorghulis.music;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.Collection;
import java.util.List;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Font;

/**
 * @class PlaylistMenu
 * @brief Provides a graphical user interface for managing user playlists.
 * @details This class extends {@link JFrame} and allows users to create new playlists, edit existing ones, and delete playlists. It utilizes {@link PlaylistManager} for handling playlist data and {@link SongManager} for managing songs within playlists.
 */
class PlaylistMenu extends JFrame {
    /**
     * @brief Instance of {@link PlaylistManager} to handle playlist operations.
     */
    private PlaylistManager playlistManager; // Playlist yöneticisi
    
    /**
     * @brief Instance of {@link SongManager} to handle song operations.
     */
    private SongManager songManager; // Şarkı yöneticisi
    
    /**
     * @brief JList component to display the list of playlists.
     */
    private JList<Playlist> playlistJList; // Playlist listesi
    
    /**
     * @brief Model for the JList to manage playlist data.
     */
    private DefaultListModel<Playlist> playlistModel; // Playlist modeli

    /**
     * @brief Constructs the PlaylistMenu with the specified PlaylistManager and SongManager.
     * @param playlistManager The {@link PlaylistManager} instance to manage playlists.
     * @param songManager The {@link SongManager} instance to manage songs.
     */
    public PlaylistMenu(PlaylistManager playlistManager, SongManager songManager) {
        getContentPane().setBackground(new Color(216, 191, 216));
        this.playlistManager = playlistManager;
        this.songManager = songManager;
        setTitle("Playlist Menu");
        setSize(634, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Playlist Modeli ve Listesi
        playlistModel = new DefaultListModel<>();
        playlistJList = new JList<>(playlistModel);
        playlistJList.setFont(new Font("Tahoma", Font.PLAIN, 13));
        playlistJList.setForeground(Color.WHITE);
        playlistJList.setBackground(Color.BLACK);
        playlistJList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        loadPlaylists();

        // Sağ panel: Playlist işlemleri
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.BLACK);
        buttonPanel.setBounds(156, 0, 475, 361);
        
        JButton createButton = new JButton("Create Playlist");
        createButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        createButton.setBorderPainted(false);
        createButton.setBackground(new Color(216, 191, 216));
        createButton.setBounds(10, 270, 142, 66);
        createButton.addActionListener(e -> createPlaylist());

        JButton editButton = new JButton("Edit Playlist");
        editButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        editButton.setBorderPainted(false);
        editButton.setBackground(new Color(216, 191, 216));
        editButton.setBounds(314, 270, 142, 66);
        editButton.addActionListener(e -> editPlaylist());

        JButton deleteButton = new JButton("Delete Playlist");
        deleteButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        deleteButton.setBorderPainted(false);
        deleteButton.setBackground(new Color(216, 191, 216));
        deleteButton.setBounds(162, 270, 142, 66);
        deleteButton.addActionListener(e -> deletePlaylist());
        buttonPanel.setLayout(null);

        buttonPanel.add(createButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        getContentPane().setLayout(null);

        // Pencereye ekle
        JScrollPane scrollPane = new JScrollPane(playlistJList);
        scrollPane.setBounds(8, 10, 139, 339);
        getContentPane().add(scrollPane);
        getContentPane().add(buttonPanel);
        
        JLabel lblNewLabel = new JLabel();
        lblNewLabel.setIcon(new ImageIcon(getClass().getResource("/assets/nota.png")));
        lblNewLabel.setBounds(-21, 0, 486, 259);
        buttonPanel.add(lblNewLabel);

        setVisible(true);
    }

    /**
     * @brief Loads all playlists from the {@link PlaylistManager} and populates the JList.
     */
    private void loadPlaylists() {
        Collection<Playlist> playlists = playlistManager.getAllPlaylists();
        playlistModel.clear();
        playlists.forEach(playlistModel::addElement);
    }

    /**
     * @brief Creates a new playlist by prompting the user for a name and selecting songs.
     * @details This method prompts the user to enter a new playlist name and select songs to add to the playlist. It then updates the playlist map and refreshes the JList upon successful creation.
     */
    private void createPlaylist() {
        String playlistName = JOptionPane.showInputDialog(this, "Enter Playlist Name:");
        if (playlistName == null || playlistName.trim().isEmpty()) {
            return;
        }

        playlistName = playlistName.trim();

        if (!playlistManager.addPlaylist(playlistName)) {
            JOptionPane.showMessageDialog(this, "Playlist already exists or invalid input.");
            return;
        }

        Playlist newPlaylist = new Playlist(playlistName);

        // Şarkı seçimi
        List<Song> allSongs = songManager.getAllSongs().stream().toList();
        if (allSongs.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No songs available to add to the playlist.");
            return;
        }

        JList<Song> songSelectionList = new JList<>(new DefaultListModel<>());
        DefaultListModel<Song> songModel = (DefaultListModel<Song>) songSelectionList.getModel();
        allSongs.forEach(songModel::addElement);
        songSelectionList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        int result = JOptionPane.showConfirmDialog(
                this,
                new JScrollPane(songSelectionList),
                "Select Songs for Playlist",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {
            List<Song> selectedSongs = songSelectionList.getSelectedValuesList();
            if (selectedSongs.isEmpty()) {
                JOptionPane.showMessageDialog(this, "You must select at least one song for the playlist.");
                return;
            }
            newPlaylist.getSongs().addAll(selectedSongs);
            boolean updateSuccess = playlistManager.updatePlaylist(playlistName, newPlaylist); // Güncelleme başarısını kontrol edin
            if (updateSuccess) {
                playlistModel.addElement(newPlaylist);
                JOptionPane.showMessageDialog(this, "Playlist created successfully.");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to create playlist.");
            }
        }
    }

    /**
     * @brief Edits the selected playlist by allowing the user to change its name and modify its songs.
     * @details This method allows the user to select a playlist from the JList, rename it, and modify the songs within the playlist. It updates the playlist map and refreshes the JList upon successful editing.
     */
    private void editPlaylist() {
        int selectedIndex = playlistJList.getSelectedIndex();
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, "Please select a playlist to edit.");
            return;
        }

        Playlist selectedPlaylist = playlistModel.getElementAt(selectedIndex);
        String oldPlaylistName = selectedPlaylist.getName(); // Eski adı saklayın

        // Yeni isim girme
        String newPlaylistName = JOptionPane.showInputDialog(this, "Enter New Playlist Name:", selectedPlaylist.getName());
        if (newPlaylistName == null || newPlaylistName.trim().isEmpty()) {
            return;
        }

        // Eğer isim değiştiyse ve yeni isim zaten varsa
        if (!newPlaylistName.equalsIgnoreCase(oldPlaylistName) && playlistManager.getAllPlaylists().stream()
                .anyMatch(p -> p.getName().equalsIgnoreCase(newPlaylistName))) {
            JOptionPane.showMessageDialog(this, "A playlist with this name already exists.");
            return;
        }

        // Şarkı seçimi
        List<Song> allSongs = songManager.getAllSongs().stream().toList();
        if (allSongs.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No songs available to add to the playlist.");
            return;
        }

        JList<Song> songSelectionList = new JList<>(new DefaultListModel<>());
        DefaultListModel<Song> songModel = (DefaultListModel<Song>) songSelectionList.getModel();
        allSongs.forEach(songModel::addElement);
        songSelectionList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        // Önceden seçili şarkıları işaretleme
        for (int i = 0; i < allSongs.size(); i++) {
            if (selectedPlaylist.getSongs().contains(allSongs.get(i))) {
                songSelectionList.addSelectionInterval(i, i);
            }
        }

        int result = JOptionPane.showConfirmDialog(
                this,
                new JScrollPane(songSelectionList),
                "Edit Songs in Playlist",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {
            List<Song> selectedSongs = songSelectionList.getSelectedValuesList();
            if (selectedSongs.isEmpty()) {
                JOptionPane.showMessageDialog(this, "You must select at least one song for the playlist.");
                return;
            }

            // Playlist güncelleme
            selectedPlaylist.setName(newPlaylistName);
            selectedPlaylist.getSongs().clear();
            selectedPlaylist.getSongs().addAll(selectedSongs);
            boolean updateSuccess = playlistManager.updatePlaylist(oldPlaylistName, selectedPlaylist); // Eski adı kullanın
            if (updateSuccess) {
                playlistModel.set(selectedIndex, selectedPlaylist);
                JOptionPane.showMessageDialog(this, "Playlist updated successfully.");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update playlist.");
            }
        }
    }

    /**
     * @brief Deletes the selected playlist after user confirmation.
     * @details This method allows the user to delete a selected playlist from the JList. It prompts for confirmation before removing the playlist from the {@link PlaylistManager} and updating the JList.
     */
    private void deletePlaylist() {
        int selectedIndex = playlistJList.getSelectedIndex();
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, "Please select a playlist to delete.");
            return;
        }

        Playlist selectedPlaylist = playlistModel.getElementAt(selectedIndex);

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete the playlist: " + selectedPlaylist.getName() + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmation == JOptionPane.YES_OPTION) {
            if (playlistManager.removePlaylist(selectedPlaylist.getName())) {
                playlistModel.remove(selectedIndex);
                JOptionPane.showMessageDialog(this, "Playlist deleted successfully.");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete playlist.");
            }
        }
    }
}

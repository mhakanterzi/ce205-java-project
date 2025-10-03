/**
 * @file PopularSongsMenu.java
 * @brief This file contains the PopularSongsMenu class responsible for displaying and managing popular songs.
 * @details The PopularSongsMenu class provides a graphical user interface for viewing, playing, and refreshing the list of popular songs. It interacts with the {@link SongManager} class to retrieve and manage song data.
 */
package com.valarmorghulis.music;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Font;

/**
 * @class PopularSongsMenu
 * @brief Provides a graphical user interface for displaying and managing popular songs.
 * @details This class extends {@link JFrame} and allows users to view a list of popular songs, play selected songs, and refresh the song list. It utilizes {@link SongManager} to handle song data and operations.
 */
class PopularSongsMenu extends JFrame {
    /**
     * @brief Instance of {@link SongManager} to handle song operations.
     */
    private SongManager songManager; // Şarkı yöneticisi
    
    /**
     * @brief JList component to display the list of popular songs.
     */
    private JList<Song> popularSongsList; // Popüler şarkılar listesi
    
    /**
     * @brief Model for the JList to manage song data.
     */
    private DefaultListModel<Song> listModel; // Liste modeli

    /**
     * @brief Constructs the PopularSongsMenu with the specified SongManager.
     * @param songManager The {@link SongManager} instance to manage songs.
     */
    public PopularSongsMenu(SongManager songManager) {
        getContentPane().setBackground(Color.BLACK);
        this.songManager = songManager;
        setTitle("Popular Songs");
        setSize(465, 443);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Liste Modeli ve JList
        listModel = new DefaultListModel<>();
        popularSongsList = new JList<>(listModel);
        popularSongsList.setFont(new Font("Lucida Fax", Font.PLAIN, 12));
        popularSongsList.setForeground(Color.WHITE);
        popularSongsList.setBackground(Color.BLACK);
        popularSongsList.setAutoscrolls(false);
        popularSongsList.setFocusable(false);
        popularSongsList.setFocusTraversalPolicyProvider(true);
        popularSongsList.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        loadPopularSongs();

        // Sağ panel: Oynat ve Yenile butonları
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBounds(0, 303, 290, 108);
        buttonPanel.setBackground(Color.BLACK);
        
        JButton playButton = new JButton("Play Song");
        playButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        playButton.setBackground(new Color(216, 191, 216));
        playButton.setBorderPainted(false);
        playButton.setBounds(52, 11, 184, 49);
        playButton.addActionListener(e -> playSelectedSong());

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setFont(new Font("Bookman Old Style", Font.BOLD, 12));
        refreshButton.setBackground(new Color(216, 191, 216));
        refreshButton.setBorderPainted(false);
        refreshButton.setBounds(52, 71, 184, 23);
        refreshButton.addActionListener(e -> loadPopularSongs());
        buttonPanel.setLayout(null);

        buttonPanel.add(playButton);
        buttonPanel.add(refreshButton);
        getContentPane().setLayout(null);

        // Pencereye ekle
        JScrollPane scrollPane = new JScrollPane(popularSongsList);
        scrollPane.setBackground(new Color(216, 191, 216));
        scrollPane.setBounds(0, 0, 290, 303);
        scrollPane.setAutoscrolls(true);
        getContentPane().add(scrollPane);
        getContentPane().add(buttonPanel);
        
        JLabel lblNewLabel = new JLabel();
        lblNewLabel.setBounds(139, -20, 358, 431);
        lblNewLabel.setIcon(new ImageIcon(getClass().getResource("/assets/pop.png")));
        getContentPane().add(lblNewLabel);

        setVisible(true);
    }

    /**
     * @brief Loads all popular songs from the {@link SongManager} and populates the JList.
     */
    private void loadPopularSongs() {
        List<Song> popularSongs = (List<Song>) songManager.getAllSongs();
        listModel.clear();
        for (Song song : popularSongs) {
            listModel.addElement(song);
        }
    }

    /**
     * @brief Plays the selected song from the JList.
     * @details This method retrieves the selected song from {@link #popularSongsList}, attempts to play it using {@link SongManager#playSong(String)}, and displays appropriate messages based on the success of the operation.
     */
    private void playSelectedSong() {
        int selectedIndex = popularSongsList.getSelectedIndex();
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, "Please select a song to play.");
            return;
        }

        Song selectedSong = listModel.getElementAt(selectedIndex);
        // Şarkıyı çalma işlemi (simüle etmek için sadece play count artırılacak)
        boolean success = songManager.playSong(selectedSong.getSongName());
        if (success) {
            JOptionPane.showMessageDialog(this, "Playing: " + selectedSong.getSongName());
            loadPopularSongs(); // Listeyi güncelle
        } else {
            JOptionPane.showMessageDialog(this, "Failed to play song.");
        }
    }
}

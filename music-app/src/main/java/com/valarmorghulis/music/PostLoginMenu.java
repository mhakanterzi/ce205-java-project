/**
 * @file PostLoginMenu.java
 * @brief This file contains the PostLoginMenu class responsible for managing the main menu after user login.
 * @details The PostLoginMenu class provides a graphical user interface for navigating to different menus such as Search Menu, Playlist Menu, Popular Songs, and Recommended Songs. It interacts with the {@link SongManager} and {@link PlaylistManager} classes to facilitate various functionalities.
 */
package com.valarmorghulis.music;

import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;

/**
 * @class PostLoginMenu
 * @brief Provides a graphical user interface for the main menu after user login.
 * @details This class extends {@link JFrame} and allows users to navigate to different functionalities such as searching for songs, managing playlists, viewing popular songs, and getting song recommendations. It utilizes {@link SongManager} and {@link PlaylistManager} to handle song and playlist operations respectively.
 */
class PostLoginMenu extends JFrame {
    /**
     * @brief Instance of {@link SongManager} to handle song operations.
     */
    private SongManager songManager;
    
    /**
     * @brief Instance of {@link PlaylistManager} to handle playlist operations.
     */
    private PlaylistManager playlistManager;

    /**
     * @brief Constructs the PostLoginMenu with the specified SongManager and PlaylistManager.
     * @param songManager The {@link SongManager} instance to manage songs.
     * @param playlistManager The {@link PlaylistManager} instance to manage playlists.
     */
    public PostLoginMenu(SongManager songManager, PlaylistManager playlistManager) {
        getContentPane().setBackground(Color.BLACK);
        this.songManager = songManager;
        this.playlistManager = playlistManager;

        setTitle("Main Menu");
        setSize(700, 460);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton searchButton = new JButton("Search Menu");
        searchButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        searchButton.setBorderPainted(false);
        searchButton.setBackground(new Color(216, 191, 216));
        searchButton.setBounds(432, 37, 220, 54);
        searchButton.addActionListener(e -> new SearchMenu(songManager, playlistManager));

        JButton playlistButton = new JButton("Playlist Menu");
        playlistButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        playlistButton.setBorderPainted(false);
        playlistButton.setBackground(new Color(216, 191, 216));
        playlistButton.setBounds(432, 110, 220, 54);
        playlistButton.addActionListener(e -> new PlaylistMenu(playlistManager, songManager));

        JButton popularSongsButton = new JButton("Popular Songs");
        popularSongsButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        popularSongsButton.setBorderPainted(false);
        popularSongsButton.setBackground(new Color(216, 191, 216));
        popularSongsButton.setBounds(432, 256, 220, 54);
        popularSongsButton.addActionListener(e -> new PopularSongsMenu(songManager));

        JButton recommendedSongsButton = new JButton("Recommended Songs");
        recommendedSongsButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        recommendedSongsButton.setBorderPainted(false);
        recommendedSongsButton.setBackground(new Color(216, 191, 216));
        recommendedSongsButton.setBounds(432, 183, 220, 54);
        recommendedSongsButton.addActionListener(e -> showRecommendedSong());

        JButton exitButton = new JButton("Exit");
        exitButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        exitButton.setBorderPainted(false);
        exitButton.setBackground(new Color(255, 204, 204));
        exitButton.setBounds(457, 338, 166, 44);
        exitButton.addActionListener(e -> System.exit(0));
        getContentPane().setLayout(null);

        getContentPane().add(searchButton);
        getContentPane().add(playlistButton);
        getContentPane().add(popularSongsButton);
        getContentPane().add(recommendedSongsButton);
        getContentPane().add(exitButton);
        
        JLabel lblNewLabel = new JLabel();
        lblNewLabel.setIcon(new ImageIcon(getClass().getResource("/assets/valar.JPG")));
        lblNewLabel.setBounds(0, 0, 478, 422);
        getContentPane().add(lblNewLabel);

        setVisible(true);
    }

    /**
     * @brief Displays a recommended song to the user.
     * @details This method retrieves all songs from {@link SongManager}, selects a random song, and displays it to the user. If no songs are available, it notifies the user accordingly.
     */
    private void showRecommendedSong() {
        // Tüm şarkıları al
        Collection<Song> songs = songManager.getAllSongs();
        
        if (songs.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Önerilecek şarkı yok.");
            return;
        }
        
        // Şarkıları bir listeye dönüştür
        List<Song> songList = new ArrayList<>(songs);
        
        // Rastgele bir indeks seç
        Random rand = new Random();
        int randomIndex = rand.nextInt(songList.size());
        
        // Rastgele seçilen şarkıyı al
        Song recommended = songList.get(randomIndex);
        
        // Şarkıyı kullanıcıya göster
        JOptionPane.showMessageDialog(this, "Önerilen Şarkı:\n" + recommended.toString(), "Recommended Song", JOptionPane.INFORMATION_MESSAGE);
    }
}

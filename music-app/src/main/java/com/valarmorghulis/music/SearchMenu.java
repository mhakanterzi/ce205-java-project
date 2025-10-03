/**
 * @file SearchMenu.java
 * @brief This file contains the SearchMenu class responsible for searching songs, artists, genres, and playlists.
 * @details The SearchMenu class provides a graphical user interface for users to search through songs, artists, genres, and playlists using both general and type-specific searches. It utilizes the {@link SongManager} and {@link PlaylistManager} classes to retrieve and manage search results, and implements the {@link KMPAlgorithm} for efficient string searching.
 */
package com.valarmorghulis.music;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.Collection;
import java.util.List;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.Font;
import java.awt.Color;

/**
 * @class SearchMenu
 * @brief Provides a graphical user interface for searching songs, artists, genres, and playlists.
 * @details This class extends {@link JFrame} and allows users to input search queries and filter results based on type (song, artist, genre, playlist). It utilizes {@link SongManager} and {@link PlaylistManager} to fetch and manage the data, and employs {@link KMPAlgorithm} for efficient search operations.
 */
class SearchMenu extends JFrame {
    /**
     * @brief Text field for entering search queries.
     */
    private JTextField searchField; // Arama çubuğu
    
    /**
     * @brief JList component to display search results.
     */
    private JList<String> resultList; // Sonuçları göstermek için liste
    
    /**
     * @brief Model for the JList to manage search result data.
     */
    private DefaultListModel<String> listModel; // Liste modeli
    
    /**
     * @brief Instance of {@link SongManager} to handle song-related operations.
     */
    private SongManager songManager; // Şarkı yöneticisi
    
    /**
     * @brief Instance of {@link PlaylistManager} to handle playlist-related operations.
     */
    private PlaylistManager playlistManager; // Playlist yöneticisi
    
    /**
     * @brief Instance of {@link KMPAlgorithm} to perform efficient string searching.
     */
    private KMPAlgorithm kmp; // KMP algoritması sınıfı

    /**
     * @brief Constructs the SearchMenu with the specified SongManager and PlaylistManager.
     * @param songManager The {@link SongManager} instance to manage songs.
     * @param playlistManager The {@link PlaylistManager} instance to manage playlists.
     */
    public SearchMenu(SongManager songManager, PlaylistManager playlistManager) {
        getContentPane().setBackground(Color.BLACK);
        this.songManager = songManager;
        this.playlistManager = playlistManager;
        this.kmp = new KMPAlgorithm();
        setTitle("Search Menu");
        setSize(411, 456);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Arama çubuğu
        JPanel searchPanel = new JPanel();
        searchPanel.setBounds(0, 6, 384, 44);
        searchPanel.setBackground(Color.BLACK);
        JLabel searchLabel = new JLabel("Search: ");
        searchLabel.setForeground(Color.WHITE);
        searchLabel.setFont(new Font("Bookman Old Style", Font.BOLD, 11));
        searchLabel.setBounds(10, -1, 78, 44);
        searchField = new JTextField();
        searchField.setBounds(62, 11, 322, 20);
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filterResults();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filterResults();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                filterResults();
            }
        });
        searchPanel.setLayout(null);

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);


        listModel = new DefaultListModel<>();
        resultList = new JList<>(listModel);
        resultList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.BLACK);
        buttonPanel.setBounds(10, 223, 374, 181);
        
        JButton searchSongsButton = new JButton("Search Songs");
        searchSongsButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        searchSongsButton.setBorderPainted(false);
        searchSongsButton.setBackground(new Color(216, 191, 216));
        searchSongsButton.setBounds(10, 11, 166, 42);
        searchSongsButton.addActionListener(e -> filterByType("song"));

        JButton searchByArtistButton = new JButton("Search by Artist");
        searchByArtistButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        searchByArtistButton.setBorderPainted(false);
        searchByArtistButton.setBackground(new Color(216, 191, 216));
        searchByArtistButton.setBounds(10, 69, 166, 42);
        searchByArtistButton.addActionListener(e -> filterByType("artist"));

        JButton searchByGenreButton = new JButton("Search by Genre");
        searchByGenreButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        searchByGenreButton.setBorderPainted(false);
        searchByGenreButton.setBackground(new Color(216, 191, 216));
        searchByGenreButton.setBounds(198, 69, 166, 42);
        searchByGenreButton.addActionListener(e -> filterByType("genre"));

        JButton searchPlaylistsButton = new JButton("Search Playlists");
        searchPlaylistsButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        searchPlaylistsButton.setBackground(new Color(216, 191, 216));
        searchPlaylistsButton.setBorderPainted(false);
        searchPlaylistsButton.setBounds(198, 11, 166, 42);
        searchPlaylistsButton.addActionListener(e -> filterByType("playlist"));

        JButton backButton = new JButton("Back to Main Menu");
        backButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        backButton.setBackground(new Color(255, 204, 204));
        backButton.setBorderPainted(false);
        backButton.setBounds(86, 122, 200, 42);
        backButton.addActionListener(e -> {
            new PostLoginMenu(songManager, playlistManager);
            dispose();
        });
        buttonPanel.setLayout(null);

        buttonPanel.add(searchSongsButton);
        buttonPanel.add(searchByArtistButton);
        buttonPanel.add(searchByGenreButton);
        buttonPanel.add(searchPlaylistsButton);
        buttonPanel.add(backButton);
        getContentPane().setLayout(null);

        getContentPane().add(searchPanel);
        JScrollPane scrollPane = new JScrollPane(resultList);
        scrollPane.setBounds(10, 61, 374, 151);
        getContentPane().add(scrollPane);
        getContentPane().add(buttonPanel);

        setVisible(true);
    }

    /**
     * @brief Filters search results based on the input query using the KMP algorithm.
     * @details This method retrieves the search query from {@link #searchField}, clears the current {@link #listModel}, and populates it with matching songs and playlists. It uses {@link KMPAlgorithm#KMPSearch(String, String)} to find occurrences of the query in the song and playlist data.
     */
    private void filterResults() {
        String query = searchField.getText().toLowerCase();
        listModel.clear();

        // Hem şarkılar hem de playlist'ler arasında genel arama yapıyoruz
        Collection<Song> songs = songManager.getAllSongs();
        for (Song song : songs) {
            List<Integer> matches = kmp.KMPSearch(song.toString().toLowerCase(), query);
            if (!matches.isEmpty()) {
                listModel.addElement("Song: " + song.toString());
            }
        }

        Collection<Playlist> playlists = playlistManager.getAllPlaylists();
        for (Playlist playlist : playlists) {
            List<Integer> matches = kmp.KMPSearch(playlist.getName().toLowerCase(), query);
            if (!matches.isEmpty()) {
                listModel.addElement("Playlist: " + playlist.toString());
            }
        }
    }

    /**
     * @brief Filters search results based on the specified type (song, artist, genre, playlist).
     * @param type The type of search to perform. Valid values are "song", "artist", "genre", and "playlist".
     */
    private void filterByType(String type) {
        String query = searchField.getText().toLowerCase();
        listModel.clear();

        switch (type) {
            case "song":
                Collection<Song> songs = songManager.getAllSongs();
                for (Song song : songs) {
                    boolean match = kmp.KMPSearch(song.getSongName().toLowerCase(), query).size() > 0;
                    if (match) {
                        listModel.addElement("Song: " + song.toString());
                    }
                }
                break;
            case "artist":
                Collection<Song> artistSongs = songManager.getAllSongs();
                for (Song song : artistSongs) {
                    boolean match = kmp.KMPSearch(song.getArtistName().toLowerCase(), query).size() > 0;
                    if (match) {
                        listModel.addElement("Song: " + song.toString());
                    }
                }
                break;
            case "genre":
                Collection<Song> genreSongs = songManager.getAllSongs();
                for (Song song : genreSongs) {
                    boolean match = kmp.KMPSearch(song.getGenreName().toLowerCase(), query).size() > 0;
                    if (match) {
                        listModel.addElement("Song: " + song.toString());
                    }
                }
                break;
            case "playlist":
                Collection<Playlist> playlists = playlistManager.getAllPlaylists();
                for (Playlist playlist : playlists) {
                    boolean match = kmp.KMPSearch(playlist.getName().toLowerCase(), query).size() > 0;
                    if (match) {
                        listModel.addElement("Playlist: " + playlist.toString());
                    }
                }
                break;
            default:
                break;
        }
    }
}

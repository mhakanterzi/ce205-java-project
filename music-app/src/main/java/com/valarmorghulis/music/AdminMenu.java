package com.valarmorghulis.music;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Font;

/**
 * @class AdminMenu
 * @brief Provides an administrative interface for managing music-related entities.
 *
 * @details This class extends JFrame and offers a graphical user interface (GUI) for administrators
 * to manage songs, artists, genres, playlists, and relationships between artists. It includes buttons
 * for various management tasks and integrates different manager classes to handle the underlying data.
 */
class AdminMenu extends JFrame {
    /**
     * @brief Manages genres within the application.
     */
    private GenreManager genreManager;

    /**
     * @brief Manages artists within the application.
     */
    private ArtistManager artistManager;

    /**
     * @brief Manages songs within the application.
     */
    private SongManager songManager;

    /**
     * @brief Manages playlists within the application.
     */
    private PlaylistManager playlistManager;

    /**
     * @brief Constructor for the AdminMenu class.
     * 
     * @param genreManager The manager responsible for genre operations.
     * @param artistManager The manager responsible for artist operations.
     * @param songManager The manager responsible for song operations.
     * @param playlistManager The manager responsible for playlist operations.
     */
    public AdminMenu(GenreManager genreManager, ArtistManager artistManager, SongManager songManager, PlaylistManager playlistManager) {
        getContentPane().setBackground(Color.BLACK);
        this.genreManager = genreManager;
        this.artistManager = artistManager;
        this.songManager = songManager;
        this.playlistManager = playlistManager;

        setTitle("Music Manager");
        setSize(760, 550); // Increased size
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        /**
         * @brief Button to manage songs.
         */
        JButton manageSongsButton = new JButton("Manage Songs");
        manageSongsButton.setFont(new Font("Bookman Old Style", Font.BOLD, 16));
        manageSongsButton.setBackground(new Color(216, 191, 216));
        manageSongsButton.setBorderPainted(false);
        manageSongsButton.setBounds(442, 181, 282, 42);
        manageSongsButton.addActionListener(e -> new SongManagerGUI(songManager, artistManager, genreManager));

        /**
         * @brief Button to manage artists.
         */
        JButton manageArtistsButton = new JButton("Manage Artists");
        manageArtistsButton.setFont(new Font("Bookman Old Style", Font.BOLD, 16));
        manageArtistsButton.setBackground(new Color(216, 191, 216));
        manageArtistsButton.setBorderPainted(false);
        manageArtistsButton.setBounds(442, 287, 282, 42);
        manageArtistsButton.addActionListener(e -> new ArtistManagerGUI(artistManager));

        /**
         * @brief Button to manage genres.
         */
        JButton manageGenresButton = new JButton("Manage Genres");
        manageGenresButton.setFont(new Font("Bookman Old Style", Font.BOLD, 16));
        manageGenresButton.setBackground(new Color(216, 191, 216));
        manageGenresButton.setBorderPainted(false);
        manageGenresButton.setBounds(442, 234, 282, 42);
        manageGenresButton.addActionListener(e -> new GenreManagerGUI(genreManager));

        /**
         * @brief Button to manage playlists.
         */
        JButton managePlaylistsButton = new JButton("Manage Playlists");
        managePlaylistsButton.setFont(new Font("Bookman Old Style", Font.BOLD, 16));
        managePlaylistsButton.setBackground(new Color(216, 191, 216));
        managePlaylistsButton.setBorderPainted(false);
        managePlaylistsButton.setBounds(442, 128, 282, 42);
        managePlaylistsButton.addActionListener(e -> new PlaylistMenu(playlistManager, songManager));

        /**
         * @brief Button to search songs.
         */
        JButton searchMenuButton = new JButton("Search Songs");
        searchMenuButton.setFont(new Font("Bookman Old Style", Font.BOLD, 16));
        searchMenuButton.setBackground(new Color(216, 191, 216));
        searchMenuButton.setBorderPainted(false);
        searchMenuButton.setBounds(442, 75, 282, 42);
        searchMenuButton.addActionListener(e -> new SearchMenu(songManager, playlistManager));

        /**
         * @brief Button to view popular songs.
         */
        JButton popularSongsButton = new JButton("Popular Songs");
        popularSongsButton.setFont(new Font("Bookman Old Style", Font.BOLD, 16));
        popularSongsButton.setBackground(new Color(216, 191, 216));
        popularSongsButton.setBorderPainted(false);
        popularSongsButton.setBounds(442, 22, 282, 42);
        popularSongsButton.addActionListener(e -> new PopularSongsMenu(songManager));

        /**
         * @brief Button to manage relationships between artists.
         */
        JButton relationshipsButton = new JButton("Manage Relationships");
        relationshipsButton.setFont(new Font("Bookman Old Style", Font.BOLD, 16));
        relationshipsButton.setBackground(new Color(216, 191, 216));
        relationshipsButton.setBorderPainted(false);
        relationshipsButton.setBounds(442, 340, 282, 42);
        relationshipsButton.addActionListener(e -> new RelationshipsManagerGUI(artistManager));

        /**
         * @brief Button to handle artist relationship traversals.
         */
        JButton traversalButton = new JButton("Artist Relationships ");
        traversalButton.setFont(new Font("Bookman Old Style", Font.BOLD, 16));
        traversalButton.setBackground(new Color(216, 191, 216));
        traversalButton.setBorderPainted(false);
        traversalButton.setBounds(442, 393, 282, 42);
        traversalButton.addActionListener(e -> new GraphTraversalGUI(artistManager));

        /**
         * @brief Button to find connected components among artists.
         */
        JButton connectedComponentsButton = new JButton("Connected Components");
        connectedComponentsButton.setFont(new Font("Bookman Old Style", Font.BOLD, 16));
        connectedComponentsButton.setBackground(new Color(216, 191, 216));
        connectedComponentsButton.setBorderPainted(false);
        connectedComponentsButton.setBounds(442, 446, 282, 42);
        connectedComponentsButton.addActionListener(e -> new ConnectedComponentsMenu(artistManager));

        /**
         * @brief Button to access Huffman Coding functionalities.
         */
        JButton compressionButton = new JButton("Huffman Coding");
        compressionButton.addActionListener(e -> new HuffmanCodingGUI(songManager));

        /**
         * @brief Button to add a new artist.
         */
        JButton addArtistButton = new JButton("Add Artist");
        addArtistButton.addActionListener(e -> addArtist());

        /**
         * @brief Button to add a new genre.
         */
        JButton addGenreButton = new JButton("Add Genre");
        addGenreButton.addActionListener(e -> addGenre());

        /**
         * @brief Button to exit the application.
         */
        JButton exitButton = new JButton("Exit");
        exitButton.setFont(new Font("Bookman Old Style", Font.BOLD, 16));
        exitButton.setBackground(new Color(204, 153, 153));
        exitButton.setBorderPainted(false);
        exitButton.setBounds(139, 450, 171, 29);
        exitButton.addActionListener(e -> System.exit(0));
        getContentPane().setLayout(null);

        // Adding buttons to the content pane
        getContentPane().add(manageSongsButton);
        getContentPane().add(manageArtistsButton);
        getContentPane().add(manageGenresButton);
        getContentPane().add(managePlaylistsButton);
        getContentPane().add(searchMenuButton);
        getContentPane().add(popularSongsButton);
        getContentPane().add(relationshipsButton);
        getContentPane().add(traversalButton);
        getContentPane().add(connectedComponentsButton);
        getContentPane().add(exitButton);
        
        /**
         * @brief Label to display an image/icon.
         */
        JLabel lblNewLabel = new JLabel();
        lblNewLabel.setIcon(new ImageIcon(getClass().getResource("/assets/valar.JPG")));
        lblNewLabel.setBounds(10, 11, 422, 439);
        getContentPane().add(lblNewLabel);

        setVisible(true);
    }

    /**
     * @brief Handles the action of adding a new artist.
     *
     * @details This method displays a dialog for entering the artist's name and
     * adds the artist to the ArtistManager if the input is valid.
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
                JOptionPane.showMessageDialog(this, "Artist added successfully.");
            } else {
                JOptionPane.showMessageDialog(this, "Artist already exists or invalid name.");
            }
        }
    }

    /**
     * @brief Handles the action of adding a new genre.
     *
     * @details This method displays a dialog for entering the genre's name and
     * adds the genre to the GenreManager if the input is valid.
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
                JOptionPane.showMessageDialog(this, "Genre added successfully.");
            } else {
                JOptionPane.showMessageDialog(this, "Genre already exists or invalid name.");
            }
        }
    }
}

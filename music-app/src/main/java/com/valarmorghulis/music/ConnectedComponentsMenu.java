package com.valarmorghulis.music;

import java.awt.BorderLayout;
import java.util.List;
import java.util.Set;

import javax.swing.*;
import java.awt.Color;
import java.awt.Font;

/**
 * @class ConnectedComponentsMenu
 * @brief Provides a graphical user interface to display connected components among artists.
 *
 * @details This class extends JFrame and offers a user interface for viewing connected components
 * within the artist collaboration graph. It utilizes the GraphTraversal class to compute connected
 * components and displays the results in a JTextArea. Users can refresh the displayed data using
 * the provided button.
 */
class ConnectedComponentsMenu extends JFrame {
    /**
     * @brief Manages artist-related operations.
     */
    private ArtistManager artistManager;

    /**
     * @brief Handles graph traversal operations to find connected components.
     */
    private GraphTraversal graphTraversal;

    /**
     * @brief Text area to display the connected components results.
     */
    private JTextArea resultArea;

    /**
     * @brief Button to refresh and reload the connected components data.
     */
    private JButton refreshButton;

    /**
     * @brief Constructor for the ConnectedComponentsMenu class.
     *
     * @param artistManager The manager responsible for artist operations.
     *
     * @details Initializes the GUI components, sets up the layout, and loads the initial
     * connected components data.
     */
    public ConnectedComponentsMenu(ArtistManager artistManager) {
        this.artistManager = artistManager;
        this.graphTraversal = new GraphTraversal(artistManager);
        setTitle("Connected Components");
        setSize(310, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);

        /**
         * @brief Initializes the JTextArea for displaying connected components.
         */
        // Result Area
        resultArea = new JTextArea();
        resultArea.setForeground(Color.WHITE);
        resultArea.setFont(new Font("Tahoma", Font.PLAIN, 12));
        resultArea.setBackground(Color.BLACK);
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBackground(new Color(216, 191, 216));
        scrollPane.setBounds(0, 0, 293, 390);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Connected Components"));
        getContentPane().add(scrollPane);

        /**
         * @brief Initializes the Refresh button to reload connected components.
         */
        // Refresh Button
        refreshButton = new JButton("Refresh");
        refreshButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        refreshButton.setBackground(new Color(216, 191, 216));
        refreshButton.setBorderPainted(false);
        refreshButton.setBounds(72, 16, 136, 41);
        refreshButton.addActionListener(e -> loadConnectedComponents());

        /**
         * @brief Panel containing the Refresh button.
         */
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.BLACK);
        buttonPanel.setBounds(0, 387, 293, 74);
        buttonPanel.setLayout(null);
        buttonPanel.add(refreshButton);
        getContentPane().add(buttonPanel);

        /**
         * @brief Label to display an image/icon related to connected components.
         */
        JLabel lblNewLabel = new JLabel();
        lblNewLabel.setIcon(new ImageIcon(getClass().getResource("/assets/artist.png")));
        lblNewLabel.setBounds(83, 11, 445, 265);
        getContentPane().add(lblNewLabel);

        loadConnectedComponents();
        setVisible(true);
    }

    /**
     * @brief Loads and displays the connected components in the JTextArea.
     *
     * @details This method retrieves all connected components using the GraphTraversal
     * class, formats the data, and displays it in the resultArea JTextArea.
     */
    // Load Connected Components
    private void loadConnectedComponents() {
        List<Set<Artist>> components = graphTraversal.findConnectedComponents();
        StringBuilder sb = new StringBuilder();
        int count = 1;
        for (Set<Artist> component : components) {
            sb.append("Component ").append(count++).append(":\n");
            for (Artist artist : component) {
                sb.append("- ").append(artist.getArtistName()).append("\n");
            }
            sb.append("\n");
        }
        resultArea.setText(sb.toString());
    }
}

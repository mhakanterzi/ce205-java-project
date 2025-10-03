/**
 * @file GraphTraversalGUI.java
 * @brief This file contains the GraphTraversalGUI class responsible for managing artist relationships through BFS and DFS algorithms.
 * @details The GraphTraversalGUI class provides a graphical user interface for finding paths between artists using Breadth-First Search (BFS) and Depth-First Search (DFS) algorithms. It interacts with the ArtistManager and GraphTraversal classes to perform the necessary operations.
 */
package com.valarmorghulis.music;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.*;
import java.awt.Font;
import java.awt.Color;
import javax.swing.border.TitledBorder;
import javax.swing.border.EtchedBorder;

/**
 * @class GraphTraversalGUI
 * @brief Provides a graphical user interface for finding artist relationships using BFS and DFS algorithms.
 * @details This class extends {@link JFrame} and allows users to input start and target artists to find the relationship path between them. It utilizes {@link ArtistManager} for managing artist data and {@link GraphTraversal} for performing graph traversal algorithms.
 */
class GraphTraversalGUI extends JFrame {
    /**
     * @brief Instance of ArtistManager to handle artist data operations.
     */
    private ArtistManager artistManager;
    
    /**
     * @brief Instance of GraphTraversal to perform BFS and DFS algorithms.
     */
    private GraphTraversal graphTraversal;

    /**
     * @brief Text field for entering the start artist's name.
     */
    private JTextField startArtistField;
    
    /**
     * @brief Text field for entering the target artist's name.
     */
    private JTextField targetArtistField;
    
    /**
     * @brief Text area to display the results of the graph traversal.
     */
    private JTextArea resultArea;

    /**
     * @brief Constructs the GraphTraversalGUI with the specified ArtistManager.
     * @param artistManager The ArtistManager instance to manage artist data.
     */
    public GraphTraversalGUI(ArtistManager artistManager) {
        getContentPane().setBackground(Color.BLACK);
        this.artistManager = artistManager;
        this.graphTraversal = new GraphTraversal(artistManager);
        setTitle("Artist Relationships (BFS / DFS)");
        setSize(376, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Giriş Paneli
        JPanel inputPanel = new JPanel();
        inputPanel.setFocusable(false);
        inputPanel.setForeground(Color.BLACK);
        inputPanel.setBackground(Color.BLACK);
        inputPanel.setBounds(0, 0, 354, 157);
        inputPanel.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "Search Parameters", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(255, 255, 255)));
        inputPanel.setLayout(null);

        JLabel label = new JLabel("Start Artist:");
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Bookman Old Style", Font.PLAIN, 14));
        label.setBounds(10, 29, 102, 23);
        inputPanel.add(label);
        
        startArtistField = new JTextField();
        startArtistField.setBounds(122, 30, 220, 23);
        inputPanel.add(startArtistField);

        JLabel label_1 = new JLabel("Target Artist:");
        label_1.setForeground(Color.WHITE);
        label_1.setFont(new Font("Bookman Old Style", Font.PLAIN, 14));
        label_1.setBounds(10, 66, 102, 23);
        inputPanel.add(label_1);
        
        targetArtistField = new JTextField();
        targetArtistField.setBounds(122, 67, 220, 23);
        inputPanel.add(targetArtistField);

        JButton bfsButton = new JButton("Find Path (BFS)");
        bfsButton.setBackground(new Color(216, 191, 216));
        bfsButton.setBorderPainted(false);
        bfsButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        bfsButton.setBounds(185, 99, 157, 48);
        bfsButton.addActionListener(e -> findPathBFS());

        JButton dfsButton = new JButton("Find Path (DFS)");
        dfsButton.setBorderPainted(false);
        dfsButton.setBackground(new Color(216, 191, 216));
        dfsButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        dfsButton.setBounds(15, 98, 157, 48);
        dfsButton.addActionListener(e -> findPathDFS());
        
        getContentPane().setLayout(null);

        inputPanel.add(bfsButton);
        inputPanel.add(dfsButton);

        getContentPane().add(inputPanel);

        // Sonuç Alanı
        resultArea = new JTextArea();
        resultArea.setForeground(Color.WHITE);
        resultArea.setBackground(Color.BLACK);
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBackground(new Color(216, 191, 216));
        scrollPane.setBounds(0, 168, 354, 293);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Result"));
        getContentPane().add(scrollPane);

        setVisible(true);
    }

    /**
     * @brief Finds the path between two artists using the Breadth-First Search (BFS) algorithm.
     * @details This method retrieves the start and target artist names from the input fields, validates them, and uses the {@link GraphTraversal#bfs(String, String)} method to find the path. The result is displayed in the result area.
     */
    private void findPathBFS() {
        String startName = startArtistField.getText().trim();
        String targetName = targetArtistField.getText().trim();

        if (startName.isEmpty() || targetName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both start and target artist names.");
            return;
        }

        List<Artist> path = graphTraversal.bfs(startName, targetName);
        if (path.isEmpty()) {
            resultArea.setText("No path found between \"" + startName + "\" and \"" + targetName + "\" using BFS.");
        } else {
            StringBuilder sb = new StringBuilder("Path found using BFS:\n");
            for (Artist artist : path) {
                sb.append(artist.getArtistName()).append(" -> ");
            }
            sb.setLength(sb.length() - 4); // Sondaki " -> " kaldır
            resultArea.setText(sb.toString());
        }
    }

    /**
     * @brief Finds the path between two artists using the Depth-First Search (DFS) algorithm.
     * @details This method retrieves the start and target artist names from the input fields, validates them, and uses the {@link GraphTraversal#dfs(String, String)} method to find the path. The result is displayed in the result area.
     */
    private void findPathDFS() {
        String startName = startArtistField.getText().trim();
        String targetName = targetArtistField.getText().trim();

        if (startName.isEmpty() || targetName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both start and target artist names.");
            return;
        }

        List<Artist> path = graphTraversal.dfs(startName, targetName);
        if (path.isEmpty()) {
            resultArea.setText("No path found between \"" + startName + "\" and \"" + targetName + "\" using DFS.");
        } else {
            StringBuilder sb = new StringBuilder("Path found using DFS:\n");
            for (Artist artist : path) {
                sb.append(artist.getArtistName()).append(" -> ");
            }
            sb.setLength(sb.length() - 4); // Sondaki " -> " kaldır
            resultArea.setText(sb.toString());
        }
    }
}

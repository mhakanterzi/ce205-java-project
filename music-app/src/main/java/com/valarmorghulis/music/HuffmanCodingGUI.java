/**
 * @file HuffmanCodingGUI.java
 * @brief This file contains the HuffmanCodingGUI class responsible for handling Huffman coding operations through a graphical user interface.
 * @details The HuffmanCodingGUI class provides a user interface for compressing and decompressing text using Huffman coding algorithms. It interacts with the SongManager class to perform the compression and decompression tasks.
 */
package com.valarmorghulis.music;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.util.Arrays;

import javax.swing.*;
import java.awt.Font;
import java.awt.Color;
import javax.swing.border.TitledBorder;
import javax.swing.border.EtchedBorder;

/**
 * @class HuffmanCodingGUI
 * @brief Provides a graphical user interface for performing Huffman coding compression and decompression.
 * @details This class extends {@link JFrame} and allows users to input text to compress or decompress using Huffman coding algorithms. It utilizes {@link SongManager} for handling the compression and decompression logic.
 */
class HuffmanCodingGUI extends JFrame {
    /**
     * @brief Instance of SongManager to handle compression and decompression operations.
     */
    private SongManager songManager;

    /**
     * @brief Text field for entering the text to compress or decompress.
     */
    private JTextField inputField;

    /**
     * @brief Text area to display the output of compression or decompression.
     */
    private JTextArea outputArea;

    /**
     * @brief Button to initiate the compression of input text.
     */
    private JButton compressButton;

    /**
     * @brief Button to initiate the decompression of input text.
     */
    private JButton decompressButton;

    /**
     * @brief Constructs the HuffmanCodingGUI with the specified SongManager.
     * @param songManager The SongManager instance to handle compression and decompression.
     */
    public HuffmanCodingGUI(SongManager songManager) {
        getContentPane().setBackground(Color.BLACK);
        this.songManager = songManager;
        setTitle("Huffman Coding for Content Compression");
        setSize(337, 260);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);

        // Giriş Paneli
        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(Color.BLACK);
        inputPanel.setBounds(0, 0, 321, 72);
        inputPanel.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "Input Text", TitledBorder.LEADING, TitledBorder.TOP, null, Color.WHITE));

        inputField = new JTextField();
        inputField.setBounds(10, 41, 302, 20);
        inputPanel.setLayout(null);
        JLabel label = new JLabel("Enter text to compress:");
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        label.setBounds(6, 16, 305, 20);
        inputPanel.add(label);
        inputPanel.add(inputField);

        getContentPane().add(inputPanel);

        // Buton Paneli
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.BLACK);
        buttonPanel.setBounds(0, 72, 321, 102);

        compressButton = new JButton("Compress");
        compressButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        compressButton.setBorderPainted(false);
        compressButton.setBackground(new Color(216, 191, 216));
        compressButton.setBounds(12, 5, 141, 86);
        compressButton.addActionListener(e -> compressText());

        decompressButton = new JButton("Decompress");
        decompressButton.setFont(new Font("Bookman Old Style", Font.BOLD, 14));
        decompressButton.setBorderPainted(false);
        decompressButton.setBackground(new Color(216, 191, 216));
        decompressButton.setBounds(168, 5, 141, 86);
        decompressButton.addActionListener(e -> decompressText());
        buttonPanel.setLayout(null);

        buttonPanel.add(compressButton);
        buttonPanel.add(decompressButton);

        getContentPane().add(buttonPanel);

        // Sonuç Alanı
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBackground(new Color(216, 191, 216));
        scrollPane.setBounds(10, 173, 301, 38);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Output"));
        getContentPane().add(scrollPane);

        setVisible(true);
    }

    /**
     * @brief Compresses the input text using Huffman coding and displays the compressed data.
     * @details This method retrieves the text from {@link #inputField}, validates it, and uses {@link SongManager#compressSongName(String)} to compress the text. The compressed byte array is then displayed in {@link #outputArea}.
     */
    private void compressText() {
        String inputText = inputField.getText().trim();
        if (inputText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter some text to compress.");
            return;
        }

        try {
            byte[] compressedData = songManager.compressSongName(inputText);
            outputArea.setText("Compressed Data (in bytes):\n" + Arrays.toString(compressedData));
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to compress text.");
            e.printStackTrace();
        }
    }

    /**
     * @brief Decompresses the input text using Huffman coding and displays the decompressed text.
     * @details This method retrieves the text from {@link #inputField}, validates it, and uses {@link SongManager#decompressSongName(byte[])} to decompress the text. The decompressed string is then displayed in {@link #outputArea}.
     */
    private void decompressText() {
        String inputText = inputField.getText().trim();
        if (inputText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter some text to decompress.");
            return;
        }

        try {
            byte[] compressedData = songManager.compressSongName(inputText);
            String decompressedText = songManager.decompressSongName(compressedData);
            outputArea.setText("Decompressed Text:\n" + decompressedText);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to decompress text.");
            e.printStackTrace();
        }
    }
}

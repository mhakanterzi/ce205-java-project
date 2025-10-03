package com.valarmorghulis.music;

import java.io.*;
import java.util.*;

/**
 * @class HuffmanCoding
 * @brief Implements Huffman coding for data compression and decompression.
 *
 * @details This class provides methods to compress and decompress data using the Huffman coding algorithm.
 * It builds a Huffman tree based on character frequencies and generates Huffman codes for efficient encoding.
 */
public class HuffmanCoding {

    /**
     * @class Node
     * @brief Represents a node in the Huffman tree.
     *
     * @details Each node can represent either a character with a specific frequency or
     * an internal node that connects two child nodes.
     */
    private static class Node implements Comparable<Node>, Serializable {
        private static final long serialVersionUID = 1L;

        /** @brief The character represented by this node. */
        char ch;

        /** @brief The frequency of the character. */
        int freq;

        /** @brief Left child node. */
        Node left;

        /** @brief Right child node. */
        Node right;

        /**
         * @brief Constructor for a leaf node.
         * @param ch The character.
         * @param freq The frequency of the character.
         */
        Node(char ch, int freq) {
            this.ch = ch;
            this.freq = freq;
        }

        /**
         * @brief Constructor for an internal node.
         * @param ch The character (null for internal nodes).
         * @param freq The combined frequency of child nodes.
         * @param left The left child node.
         * @param right The right child node.
         */
        Node(char ch, int freq, Node left, Node right) {
            this.ch = ch;
            this.freq = freq;
            this.left = left;
            this.right = right;
        }

        /**
         * @brief Compares two nodes based on their frequency.
         * @param o The other node to compare.
         * @return The difference in frequency.
         */
        @Override
        public int compareTo(Node o) {
            return this.freq - o.freq;
        }

        /**
         * @brief Checks if the node is a leaf node.
         * @return True if the node has no children, false otherwise.
         */
        public boolean isLeaf() {
            return this.left == null && this.right == null;
        }
    }

    /** @brief The root of the Huffman tree. */
    private Node root;

    /** @brief Maps characters to their Huffman codes. */
    private Map<Character, String> huffmanCodes;

    /** @brief Maps Huffman codes back to their characters. */
    private Map<String, Character> reverseCodes;

    /**
     * @brief Compresses the given string into a byte array using Huffman coding.
     * @param data The string to compress.
     * @return The compressed data as a byte array.
     * @throws IOException If an I/O error occurs.
     */
    public byte[] compress(String data) throws IOException {
        if (data == null || data.isEmpty()) {
            return new byte[0];
        }

        // 1. Build frequency map
        Map<Character, Integer> freqMap = buildFrequencyMap(data);

        // 2. Build Huffman tree
        buildHuffmanTree(freqMap);

        // 3. Generate Huffman codes
        buildHuffmanCodes();

        // 4. Encode the data
        StringBuilder encodedData = new StringBuilder();
        for (char ch : data.toCharArray()) {
            encodedData.append(huffmanCodes.get(ch));
        }

        // 5. Write compressed data
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        DataOutputStream dos = new DataOutputStream(baos);

        // Write frequency map
        dos.writeInt(freqMap.size());
        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            dos.writeChar(entry.getKey());
            dos.writeInt(entry.getValue());
        }

        // Write the length of encoded data
        dos.writeInt(encodedData.length());

        // Write encoded data as bytes
        writeBitStringAsBytes(encodedData.toString(), dos);

        dos.flush();
        return baos.toByteArray();
    }

    /**
     * @brief Decompresses the given byte array back into a string using Huffman coding.
     * @param compressedData The compressed data as a byte array.
     * @return The decompressed string.
     * @throws IOException If an I/O error occurs.
     */
    public String decompress(byte[] compressedData) throws IOException {
        if (compressedData == null || compressedData.length == 0) {
            return "";
        }

        ByteArrayInputStream bais = new ByteArrayInputStream(compressedData);
        DataInputStream dis = new DataInputStream(bais);

        // Read frequency map
        int distinctCharCount = dis.readInt();
        Map<Character, Integer> freqMap = new HashMap<>();
        for (int i = 0; i < distinctCharCount; i++) {
            char c = dis.readChar();
            int freq = dis.readInt();
            freqMap.put(c, freq);
        }

        // Rebuild Huffman tree and codes
        buildHuffmanTree(freqMap);
        buildHuffmanCodes();

        // Read encoded data length
        int encodedLength = dis.readInt();

        // Read the bit string
        StringBuilder allBits = readRemainingAsBitString(dis);

        if (encodedLength < allBits.length()) {
            allBits.setLength(encodedLength);
        }

        // Decode the bit string
        StringBuilder decodedData = new StringBuilder();
        StringBuilder currentCode = new StringBuilder();

        for (int i = 0; i < allBits.length(); i++) {
            currentCode.append(allBits.charAt(i));
            if (reverseCodes.containsKey(currentCode.toString())) {
                decodedData.append(reverseCodes.get(currentCode.toString()));
                currentCode.setLength(0);
            }
        }
        return decodedData.toString();
    }

    /**
     * @brief Builds a frequency map from the given data.
     * @param data The input string.
     * @return A map of characters to their frequencies.
     */
    private Map<Character, Integer> buildFrequencyMap(String data) {
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char c : data.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }
        return freqMap;
    }

    /**
     * @brief Builds a Huffman tree based on the given frequency map.
     * @param freqMap A map of characters to their frequencies.
     */
    private void buildHuffmanTree(Map<Character, Integer> freqMap) {
        PriorityQueue<Node> pq = new PriorityQueue<>();
        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            pq.add(new Node(entry.getKey(), entry.getValue()));
        }

        if (pq.size() == 1) {
            pq.add(new Node('\0', 0));
        }

        while (pq.size() > 1) {
            Node left = pq.poll();
            Node right = pq.poll();
            Node parent = new Node('\0', left.freq + right.freq, left, right);
            pq.add(parent);
        }
        root = pq.poll();
    }

    /**
     * @brief Generates Huffman codes for each character in the tree.
     */
    private void buildHuffmanCodes() {
        huffmanCodes = new HashMap<>();
        reverseCodes = new HashMap<>();
        buildCodesRecursive(root, "");
    }

    /**
     * @brief Recursively generates Huffman codes.
     * @param node The current node in the Huffman tree.
     * @param code The current Huffman code.
     */
    private void buildCodesRecursive(Node node, String code) {
        if (node == null) return;

        if (node.isLeaf()) {
            huffmanCodes.put(node.ch, code);
            reverseCodes.put(code, node.ch);
            return;
        }

        buildCodesRecursive(node.left, code + "0");
        buildCodesRecursive(node.right, code + "1");
    }

    /**
     * @brief Writes a bit string as bytes to the output stream.
     * @param bitString The bit string to write.
     * @param dos The output stream.
     * @throws IOException If an I/O error occurs.
     */
    private void writeBitStringAsBytes(String bitString, DataOutputStream dos) throws IOException {
        for (int i = 0; i < bitString.length(); i += 8) {
            String byteStr = bitString.substring(i, Math.min(i + 8, bitString.length()));
            if (byteStr.length() < 8) {
                byteStr = String.format("%-8s", byteStr).replace(' ', '0');
            }
            int value = Integer.parseInt(byteStr, 2);
            dos.writeByte(value);
        }
    }

    /**
     * @brief Reads the remaining bytes and converts them into a bit string.
     * @param dis The input stream.
     * @return A bit string representing the remaining data.
     * @throws IOException If an I/O error occurs.
     */
    private StringBuilder readRemainingAsBitString(DataInputStream dis) throws IOException {
        StringBuilder binaryString = new StringBuilder();
        while (true) {
            try {
                byte b = dis.readByte();
                String byteStr = String.format("%8s", Integer.toBinaryString(b & 0xFF))
                        .replace(' ', '0');
                binaryString.append(byteStr);
            } catch (EOFException e) {
                break;
            }
        }
        return binaryString;
    }
}

package com.valarmorghulis.music;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.*;

/**
 * @class CompressionManager
 * @brief Provides methods for compressing and decompressing text and files.
 *
 * @details This class utilizes Java's built-in compression libraries to perform
 * text and file compression using the Deflater and Inflater streams. It supports
 * compressing strings into byte arrays and decompressing byte arrays back into strings.
 * Additionally, it includes methods for compressing and decompressing files, specifically
 * text files in this implementation.
 */
public class CompressionManager {

    /**
     * @brief Compresses the given text data into a byte array using Deflater.
     *
     * @param data The string data to compress.
     * @return A byte array representing the compressed data, or null if input is invalid.
     * @throws IOException If an I/O error occurs during compression.
     *
     * @details This method checks if the input data is valid, then uses a DeflaterOutputStream
     * with the best compression level to compress the UTF-8 encoded bytes of the input string.
     */
    public byte[] compressText(String data) throws IOException {
        if (data == null || data.length() == 0) {
            return null;
        }
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        DeflaterOutputStream dos = new DeflaterOutputStream(bos, new Deflater(Deflater.BEST_COMPRESSION));
        dos.write(data.getBytes("UTF-8"));
        dos.close();
        return bos.toByteArray();
    }

    /**
     * @brief Decompresses the given byte array back into a string using Inflater.
     *
     * @param compressedData The byte array containing compressed data.
     * @return The decompressed string, or null if input is invalid.
     * @throws IOException If an I/O error occurs during decompression.
     *
     * @details This method checks if the input byte array is valid, then uses an InflaterInputStream
     * to decompress the data. The decompressed bytes are then converted back into a UTF-8 string.
     */
    public String decompressText(byte[] compressedData) throws IOException {
        if (compressedData == null || compressedData.length == 0) {
            return null;
        }
        ByteArrayInputStream bis = new ByteArrayInputStream(compressedData);
        InflaterInputStream iis = new InflaterInputStream(bis, new Inflater());
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        int len;
        while ((len = iis.read(buffer)) > 0) {
            bos.write(buffer, 0, len);
        }
        iis.close();
        return new String(bos.toByteArray(), "UTF-8");
    }

    /**
     * @brief Compresses a file located at the given file path.
     *
     * @param filePath The path to the file to compress.
     * @return A byte array representing the compressed file data.
     * @throws IOException If an I/O error occurs during file reading or compression.
     *
     * @details This method reads the entire content of the specified file as a UTF-8 string,
     * then compresses it using the `compressText` method. Note that this implementation
     * is currently only valid for text files.
     */
    public byte[] compressFile(String filePath) throws IOException {
        // File reading and compression operations
        // This example is only valid for text files
        String data = new String(java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(filePath)), "UTF-8");
        return compressText(data);
    }

    /**
     * @brief Decompresses the given byte array back into a string.
     *
     * @param compressedData The byte array containing compressed file data.
     * @return The decompressed string representing the original file content.
     * @throws IOException If an I/O error occurs during decompression.
     *
     * @details This method uses the `decompressText` method to convert the compressed byte array
     * back into the original string data.
     */
    public String decompressFile(byte[] compressedData) throws IOException {
        return decompressText(compressedData);
    }
}

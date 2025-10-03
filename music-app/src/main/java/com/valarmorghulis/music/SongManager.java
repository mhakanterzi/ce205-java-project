/**
 * @file SongManager.java
 * @brief This file contains the SongManager class responsible for managing songs within the application.
 * @details The SongManager class provides functionalities to add, remove, update, and play songs. It handles the persistence of song data by serializing and deserializing data to and from a binary file. Additionally, it incorporates compression and decompression of song names using the {@link CompressionManager} and implements the KMP algorithm for efficient search operations.
 */
package com.valarmorghulis.music;

import java.io.*;
import java.util.Collection;

public class SongManager {
    /**
     * @brief The file path where song information is stored.
     */
    private static final String SONG_FILE = "Songs.bin";
    
    /**
     * @brief HashTable to store songs with song name as the key.
     */
    private HashTable<String, Song> songTable;
    
    /**
     * @brief The size of the hash table used for storing songs.
     */
    private int tableSize = 100; // Hash tablosu boyutu
    
    /**
     * @brief Instance of {@link CompressionManager} to handle text compression and decompression.
     */
    private CompressionManager compressionManager;

    /**
     * @brief Constructs the SongManager and initializes the song table by loading existing songs.
     */
    public SongManager() {
        compressionManager = new CompressionManager();
        songTable = loadSongs();
    }

    /**
     * @brief Loads songs from the persistent storage into the hash table.
     * @return A {@link HashTable} containing all loaded songs.
     */
    @SuppressWarnings("unchecked")
    private HashTable<String, Song> loadSongs() {
        HashTable<String, Song> table = new HashTable<>(tableSize);
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SONG_FILE))) {
            Object obj = ois.readObject();
            // Java 16 Type Pattern yerine klasik instanceof kullanımı:
            if (obj instanceof HashTable<?, ?>) {
                table = (HashTable<String, Song>) obj;
            }
        } catch (FileNotFoundException e) {
            // Dosya yoksa, boş bir tablo oluştur
            table = new HashTable<>(tableSize);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            table = new HashTable<>(tableSize);
        }
        return table;
    }

    /**
     * @brief Saves the current state of songs to the persistent storage.
     */
    private void saveSongs() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SONG_FILE))) {
            oos.writeObject(songTable);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * @brief Adds a new song to the song table.
     * @param song The {@link Song} object to be added.
     * @return {@code true} if the song was added successfully; {@code false} if the song already exists.
     */
    public boolean addSong(Song song) {
        if (songTable.get(song.getSongName().toLowerCase()) != null) {
            return false; // Şarkı zaten var
        }
        songTable.put(song.getSongName().toLowerCase(), song);
        saveSongs();
        return true;
    }

    /**
     * @brief Removes an existing song from the song table.
     * @param songName The name of the song to be removed.
     * @return {@code true} if the song was removed successfully; {@code false} otherwise.
     */
    public boolean removeSong(String songName) {
        if (songTable.remove(songName.toLowerCase())) {
            saveSongs();
            return true;
        }
        return false;
    }

    /**
     * @brief Updates the details of an existing song.
     * @param oldSongName The current name of the song to be updated.
     * @param updatedSong The {@link Song} object containing updated information.
     * @return {@code true} if the song was updated successfully; {@code false} if a song with the new name already exists.
     */
    public boolean updateSong(String oldSongName, Song updatedSong) {
        if (!oldSongName.equalsIgnoreCase(updatedSong.getSongName()) && songTable.get(updatedSong.getSongName().toLowerCase()) != null) {
            return false; // Yeni isimde bir şarkı zaten var
        }
        songTable.remove(oldSongName.toLowerCase());
        songTable.put(updatedSong.getSongName().toLowerCase(), updatedSong);
        saveSongs();
        return true;
    }

    /**
     * @brief Plays the specified song by incrementing its play count.
     * @param songName The name of the song to be played.
     * @return {@code true} if the song exists and was played successfully; {@code false} otherwise.
     */
    public boolean playSong(String songName) {
        Song song = songTable.get(songName.toLowerCase());
        if (song != null) {
            song.incrementPlayCount();
            saveSongs();
            return true;
        }
        return false;
    }

    /**
     * @brief Retrieves all songs from the song table.
     * @return A {@link Collection} of {@link Song} objects representing all songs.
     */
    public Collection<Song> getAllSongs() {
        return songTable.values();
    }

    /**
     * @brief Compresses the song name using Huffman coding.
     * @param songName The name of the song to be compressed.
     * @return A byte array representing the compressed song name.
     * @throws IOException If an I/O error occurs during compression.
     */
    public byte[] compressSongName(String songName) throws IOException {
        return compressionManager.compressText(songName);
    }

    /**
     * @brief Decompresses the song name using Huffman coding.
     * @param compressedData The byte array representing the compressed song name.
     * @return The decompressed song name as a {@link String}.
     * @throws IOException If an I/O error occurs during decompression.
     */
    public String decompressSongName(byte[] compressedData) throws IOException {
        return compressionManager.decompressText(compressedData);
    }

    /**
     * @brief Saves songs with compressed song names to the persistent storage.
     * @details This method compresses the song names using {@link CompressionManager#compressText(String)} and saves the compressed data to the song file.
     */
    public void saveCompressedSongs() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SONG_FILE))) {
            // Şarkı isimlerini sıkıştır
            HashTable<String, byte[]> compressedTable = new HashTable<>(tableSize);
            for (Song song : songTable.values()) {
                byte[] compressedName = compressionManager.compressText(song.getSongName());
                compressedTable.put(song.getSongName().toLowerCase(), compressedName);
            }
            oos.writeObject(compressedTable);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * @brief Loads songs with decompressed song names from the persistent storage.
     * @details This method reads compressed song names from the song file, decompresses them using {@link CompressionManager#decompressText(byte[])}, and updates the song table accordingly.
     */
    public void loadCompressedSongs() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SONG_FILE))) {
            Object obj = ois.readObject();
            // Java 16 'Type Pattern' yerine klasik instanceof kullanımı
            if (obj instanceof HashTable<?, ?>) {
                HashTable<String, byte[]> compressedTable = (HashTable<String, byte[]>) obj;
                for (String key : compressedTable.keys()) {
                    byte[] compressedName = compressedTable.get(key);
                    String decompressedName = compressionManager.decompressText(compressedName);
                    Song song = songTable.get(key);
                    if (song != null) {
                        song.setSongName(decompressedName);
                    }
                }
            }
        } catch (FileNotFoundException e) {
            // Dosya yoksa, boş bir tablo oluştur
            songTable = new HashTable<>(tableSize);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            songTable = new HashTable<>(tableSize);
        }
    }
}

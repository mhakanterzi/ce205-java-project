/**
 * @file GenreManager.java
 * @brief This file contains the GenreManager class responsible for managing music genres.
 * @details The GenreManager class provides functionalities to add, remove, update, and retrieve music genres.
 */
package com.valarmorghulis.music;

import java.io.*;
import java.util.Collection;

/**
 * @class GenreManager
 * @brief Manages music genres including addition, removal, update, and retrieval of genres.
 * @details This class handles the storage and manipulation of music genres using a hash table. It supports operations such as adding a new genre, removing an existing genre, updating genre names, and fetching genres from persistent storage.
 */
public class GenreManager {
    /**
     * @brief The file path where genres are stored.
     */
    private static final String GENRE_FILE = "Genres.bin";
    
    /**
     * @brief Hash table to store genres with genre name as the key.
     */
    private HashTable<String, Genre> genreTable;
    
    /**
     * @brief The size of the hash table.
     */
    private int tableSize = 100; // Hash tablosu boyutu

    /**
     * @brief Constructs a GenreManager and initializes the genre table by loading existing genres.
     */
    public GenreManager() {
        genreTable = loadGenres();
    }

    /**
     * @brief Loads genres from the persistent storage into the hash table.
     * @return A HashTable containing all loaded genres.
     */
    @SuppressWarnings("unchecked")
    private HashTable<String, Genre> loadGenres() {
        HashTable<String, Genre> table = new HashTable<>(tableSize);
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(GENRE_FILE))) {
            Object obj = ois.readObject();
            // Java 16 Type Pattern yerine klasik instanceof
            if (obj instanceof HashTable<?, ?>) {
                table = (HashTable<String, Genre>) obj;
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
     * @brief Saves the current state of genres to the persistent storage.
     */
    private void saveGenres() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(GENRE_FILE))) {
            oos.writeObject(genreTable);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * @brief Adds a new genre to the genre table.
     * @param genreName The name of the genre to be added.
     * @return {@code true} if the genre was added successfully; {@code false} otherwise.
     */
    public boolean addGenre(String genreName) {
        if (genreName == null || genreName.trim().isEmpty() || genreTable.get(genreName.trim().toLowerCase()) != null) {
            return false;
        }
        Genre newGenre = new Genre(genreName.trim());
        genreTable.put(newGenre.getGenreName().toLowerCase(), newGenre);
        saveGenres();
        return true;
    }

    /**
     * @brief Removes an existing genre from the genre table.
     * @param genreName The name of the genre to be removed.
     * @return {@code true} if the genre was removed successfully; {@code false} otherwise.
     */
    public boolean removeGenre(String genreName) {
        Genre genre = genreTable.get(genreName.trim().toLowerCase());
        if (genre != null) {
            genreTable.remove(genreName.trim().toLowerCase());
            saveGenres();
            return true;
        }
        return false;
    }

    /**
     * @brief Updates the name of an existing genre.
     * @param oldName The current name of the genre.
     * @param newName The new name to be assigned to the genre.
     * @return {@code true} if the genre was updated successfully; {@code false} otherwise.
     */
    public boolean updateGenre(String oldName, String newName) {
        if (newName == null || newName.trim().isEmpty()) {
            return false;
        }
        oldName = oldName.trim();
        newName = newName.trim();
        if (!oldName.equalsIgnoreCase(newName) && genreTable.get(newName.toLowerCase()) != null) {
            return false; // Yeni isimde bir tür zaten var
        }
        Genre genre = genreTable.get(oldName.toLowerCase());
        if (genre != null) {
            genre.setGenreName(newName);
            genreTable.remove(oldName.toLowerCase());
            genreTable.put(newName.toLowerCase(), genre);
            saveGenres();
            return true;
        }
        return false;
    }

    /**
     * @brief Retrieves all genres from the genre table.
     * @return A {@code Collection} of {@code Genre} objects representing all genres.
     */
    public Collection<Genre> getAllGenres() {
        return genreTable.values();
    }

    /**
     * @brief Retrieves a specific genre by its name.
     * @param genreName The name of the genre to retrieve.
     * @return The {@code Genre} object if found; {@code null} otherwise.
     */
    public Genre getGenre(String genreName) {
        return genreTable.get(genreName.trim().toLowerCase());
    }
}

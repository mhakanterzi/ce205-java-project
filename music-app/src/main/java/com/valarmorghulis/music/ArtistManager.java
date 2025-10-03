package com.valarmorghulis.music;

import java.io.*;
import java.util.Collection;

/**
 * @class ArtistManager
 * @brief Manages artists within the music application.
 *
 * @details This class handles operations related to artists, including adding,
 * removing, updating artists, and managing collaborations between artists.
 * It utilizes a hash table for efficient storage and retrieval of artist data.
 */
public class ArtistManager {
    /**
     * @brief The file path where artist data is stored.
     */
    private static final String ARTIST_FILE = "Artists.bin";

    /**
     * @brief Hash table to store artists with their names as keys.
     */
    private HashTable<String, Artist> artistTable;

    /**
     * @brief The initial size of the hash table.
     */
    private int tableSize = 100; // Hash table size

    /**
     * @brief Constructor for the ArtistManager class.
     *
     * Initializes the artist table by loading existing artists from the storage file.
     */
    public ArtistManager() {
        artistTable = loadArtists();
    }

    /**
     * @brief Loads artists from the storage file into the hash table.
     *
     * @return A hash table containing all loaded artists.
     *
     * @details This method attempts to read the artist data from a binary file.
     * If the file does not exist or an error occurs during reading, a new
     * empty hash table is created.
     */
    @SuppressWarnings("unchecked")
    protected HashTable<String, Artist> loadArtists() {
        HashTable<String, Artist> table = new HashTable<>(tableSize);
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARTIST_FILE))) {
            Object obj = ois.readObject();
            // Compatibility check for older versions using instanceof
            if (obj instanceof HashTable<?, ?>) {
                table = (HashTable<String, Artist>) obj;
            }
        } catch (FileNotFoundException e) {
            // If file does not exist, create an empty table
            table = new HashTable<>(tableSize);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            table = new HashTable<>(tableSize);
        }
        return table;
    }

    /**
     * @brief Saves the current state of artists to the storage file.
     *
     * @details This method serializes the hash table containing all artists
     * and writes it to a binary file for persistent storage.
     */
    protected void saveArtists() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARTIST_FILE))) {
            oos.writeObject(artistTable);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * @brief Adds a new artist to the manager.
     *
     * @param artistName The name of the artist to add.
     * @return True if the artist was added successfully, false otherwise.
     *
     * @details This method trims the artist name, checks for validity and uniqueness,
     * and then adds the artist to the hash table. It also saves the updated table
     * to persistent storage.
     */
    public boolean addArtist(String artistName) {
        if (artistName == null || artistName.trim().isEmpty() || artistTable.get(artistName.trim().toLowerCase()) != null) {
            return false;
        }
        Artist newArtist = new Artist(artistName.trim());
        artistTable.put(newArtist.getArtistName().toLowerCase(), newArtist);
        saveArtists();
        return true;
    }

    /**
     * @brief Removes an existing artist from the manager.
     *
     * @param artistName The name of the artist to remove.
     * @return True if the artist was removed successfully, false otherwise.
     *
     * @details This method retrieves the artist from the hash table, removes all
     * collaborations associated with the artist, and then removes the artist from
     * the hash table. It also saves the updated table to persistent storage.
     */
    public boolean removeArtist(String artistName) {
        Artist artist = artistTable.get(artistName.trim().toLowerCase());
        if (artist != null) {
            // Remove collaborations
            for (Artist collaborator : artist.getCollaborations()) {
                collaborator.getCollaborations().remove(artist);
            }
            artistTable.remove(artistName.trim().toLowerCase());
            saveArtists();
            return true;
        }
        return false;
    }

    /**
     * @brief Updates the name of an existing artist.
     *
     * @param oldName The current name of the artist.
     * @param newName The new name to assign to the artist.
     * @return True if the artist was updated successfully, false otherwise.
     *
     * @details This method ensures that the new name is valid and not already taken.
     * It then updates the artist's name in the hash table and saves the changes.
     */
    public boolean updateArtist(String oldName, String newName) {
        if (newName == null || newName.trim().isEmpty()) {
            return false;
        }
        oldName = oldName.trim();
        newName = newName.trim();
        if (!oldName.equalsIgnoreCase(newName) && artistTable.get(newName.toLowerCase()) != null) {
            return false; // An artist with the new name already exists
        }
        Artist artist = artistTable.get(oldName.toLowerCase());
        if (artist != null) {
            artist.setArtistName(newName);
            artistTable.remove(oldName.toLowerCase());
            artistTable.put(newName.toLowerCase(), artist);
            saveArtists();
            return true;
        }
        return false;
    }

    /**
     * @brief Adds a collaboration between two artists.
     *
     * @param artistName1 The name of the first artist.
     * @param artistName2 The name of the second artist.
     * @return True if the collaboration was added successfully, false otherwise.
     *
     * @details This method ensures that both artists exist and are not the same.
     * It then establishes a mutual collaboration between the two artists and saves the changes.
     */
    public boolean addCollaboration(String artistName1, String artistName2) {
        Artist artist1 = artistTable.get(artistName1.trim().toLowerCase());
        Artist artist2 = artistTable.get(artistName2.trim().toLowerCase());
        if (artist1 != null && artist2 != null && !artist1.equals(artist2)) {
            artist1.addCollaboration(artist2);
            saveArtists();
            return true;
        }
        return false;
    }

    /**
     * @brief Removes a collaboration between two artists.
     *
     * @param artistName1 The name of the first artist.
     * @param artistName2 The name of the second artist.
     * @return True if the collaboration was removed successfully, false otherwise.
     *
     * @details This method ensures that both artists exist and that a collaboration
     * between them exists. It then removes the mutual collaboration and saves the changes.
     */
    public boolean removeCollaboration(String artistName1, String artistName2) {
        Artist artist1 = artistTable.get(artistName1.trim().toLowerCase());
        Artist artist2 = artistTable.get(artistName2.trim().toLowerCase());
        if (artist1 != null && artist2 != null && artist1.getCollaborations().contains(artist2)) {
            artist1.removeCollaboration(artist2);
            saveArtists();
            return true;
        }
        return false;
    }

    /**
     * @brief Retrieves all artists managed by the ArtistManager.
     *
     * @return A collection of all artists.
     *
     * @details This method returns all the artist objects stored in the hash table.
     */
    public Collection<Artist> getAllArtists() {
        return artistTable.values();
    }

    /**
     * @brief Retrieves a specific artist by name.
     *
     * @param artistName The name of the artist to retrieve.
     * @return The Artist object if found, or null otherwise.
     *
     * @details This method searches the hash table for an artist with the specified name.
     */
    public Artist getArtist(String artistName) {
        return artistTable.get(artistName.trim().toLowerCase());
    }
}

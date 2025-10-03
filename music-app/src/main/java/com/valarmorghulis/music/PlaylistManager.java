/**
 * @file PlaylistManager.java
 * @brief This file contains the PlaylistManager class responsible for managing user playlists.
 * @details The PlaylistManager class provides functionalities to add, remove, update, and retrieve playlists. It handles the persistence of playlists by serializing and deserializing data to and from a binary file.
 */
package com.valarmorghulis.music;

import java.io.*;
import java.util.Collection;
import java.util.HashMap;

/**
 * @class PlaylistManager
 * @brief Manages user playlists including addition, removal, updating, and retrieval of playlists.
 * @details This class handles the storage and manipulation of user playlists using a HashMap. It supports operations such as adding a new playlist, removing an existing playlist, updating playlist details, and fetching all playlists from persistent storage.
 */
public class PlaylistManager {
    /**
     * @brief The file path where playlists are stored.
     */
    private static final String PLAYLIST_FILE = "Playlists.bin";
    
    /**
     * @brief HashMap to store playlists with playlist name as the key.
     */
    private HashMap<String, Playlist> playlistMap;

    /**
     * @brief Constructs a PlaylistManager and initializes the playlist map by loading existing playlists.
     */
    public PlaylistManager() {
        playlistMap = loadPlaylists();
    }

    /**
     * @brief Loads playlists from the persistent storage into the HashMap.
     * @return A {@link HashMap} containing all loaded playlists.
     */
    @SuppressWarnings("unchecked")
    private HashMap<String, Playlist> loadPlaylists() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(PLAYLIST_FILE))) {
            return (HashMap<String, Playlist>) ois.readObject();
        } catch (Exception e) {
            return new HashMap<>();
        }
    }

    /**
     * @brief Saves the current state of playlists to the persistent storage.
     */
    private void savePlaylists() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PLAYLIST_FILE))) {
            oos.writeObject(playlistMap);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * @brief Adds a new playlist to the playlist map.
     * @param playlistName The name of the playlist to be added.
     * @return {@code true} if the playlist was added successfully; {@code false} otherwise.
     */
    public boolean addPlaylist(String playlistName) {
        if (playlistName == null || playlistName.trim().isEmpty() || playlistMap.containsKey(playlistName.trim().toLowerCase())) {
            return false;
        }
        Playlist newPlaylist = new Playlist(playlistName.trim());
        playlistMap.put(newPlaylist.getName().toLowerCase(), newPlaylist);
        savePlaylists();
        return true;
    }

    /**
     * @brief Removes an existing playlist from the playlist map.
     * @param playlistName The name of the playlist to be removed.
     * @return {@code true} if the playlist was removed successfully; {@code false} otherwise.
     */
    public boolean removePlaylist(String playlistName) {
        if (playlistMap.containsKey(playlistName.trim().toLowerCase())) {
            playlistMap.remove(playlistName.trim().toLowerCase());
            savePlaylists();
            return true;
        }
        return false;
    }

    /**
     * @brief Updates an existing playlist with new details.
     * @param oldName The current name of the playlist to be updated.
     * @param updatedPlaylist The {@link Playlist} object containing updated playlist information.
     * @return {@code true} if the playlist was updated successfully; {@code false} otherwise.
     */
    public boolean updatePlaylist(String oldName, Playlist updatedPlaylist) {
        if (oldName == null || updatedPlaylist == null) {
            return false;
        }
        String oldKey = oldName.trim().toLowerCase();
        String newKey = updatedPlaylist.getName().trim().toLowerCase();

        // Eğer yeni isim farklıysa ve yeni isim zaten varsa
        if (!oldKey.equals(newKey) && playlistMap.containsKey(newKey)) {
            return false;
        }

        // Eski playlist'i kaldır
        playlistMap.remove(oldKey);

        // Yeni playlist'i ekle
        playlistMap.put(newKey, updatedPlaylist);
        savePlaylists();
        return true;
    }

    /**
     * @brief Retrieves all playlists from the playlist map.
     * @return A {@code Collection} of {@link Playlist} objects representing all playlists.
     */
    public Collection<Playlist> getAllPlaylists() {
        return playlistMap.values();
    }
}

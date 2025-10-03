package com.valarmorghulis.music;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @class Playlist
 * @brief Represents a music playlist containing a list of songs.
 *
 * @details This class manages the playlist name and the collection of songs within it.
 * It provides methods to retrieve, modify, and display playlist details.
 */
public class Playlist implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * @brief The name of the playlist.
     */
    private String name;

    /**
     * @brief The list of songs in the playlist.
     */
    private List<Song> songs;

    /**
     * @brief Constructor for the Playlist class.
     * 
     * @param name The name of the playlist.
     */
    public Playlist(String name) {
        this.name = name;
        this.songs = new ArrayList<>();
    }

    /**
     * @brief Retrieves the name of the playlist.
     * 
     * @return The name of the playlist.
     */
    public String getName() {
        return name;
    }

    /**
     * @brief Retrieves the list of songs in the playlist.
     * 
     * @return A list of songs in the playlist.
     */
    public List<Song> getSongs() {
        return songs;
    }

    /**
     * @brief Sets the name of the playlist.
     * 
     * @param name The new name for the playlist.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @brief Sets the list of songs in the playlist.
     * 
     * @param songs A list of songs to be added to the playlist.
     */
    public void setSongs(List<Song> songs) {
        this.songs = songs;
    }

    /**
     * @brief Returns a string representation of the playlist.
     * 
     * @return The name of the playlist along with the number of songs it contains.
     */
    @Override
    public String toString() {
        return name + " (" + songs.size() + " songs)";
    }

    /**
     * @brief Checks if two playlists are equal based on their name.
     * 
     * @param o The object to compare.
     * @return True if the playlists have the same name, false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Playlist playlist = (Playlist) o;

        return name.equalsIgnoreCase(playlist.name);
    }

    /**
     * @brief Generates the hash code for the playlist based on its name.
     * 
     * @return The hash code of the playlist.
     */
    @Override
    public int hashCode() {
        return name.toLowerCase().hashCode();
    }
}

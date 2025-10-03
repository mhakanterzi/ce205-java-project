package com.valarmorghulis.music;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * @class Artist
 * @brief Represents a music artist.
 *
 * @details This class manages an artist's name and collaborations.
 * It includes functionality to add and remove collaborations.
 */
public class Artist implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * @brief The name of the artist.
     */
    private String artistName;

    /**
     * @brief A set containing the artist's collaborations with other artists.
     */
    private Set<Artist> collaborations;

    /**
     * @brief Constructor for the Artist class.
     * 
     * @param artistName The name of the artist.
     */
    public Artist(String artistName) {
        this.artistName = artistName;
        this.collaborations = new HashSet<>();
    }

    /**
     * @brief Gets the name of the artist.
     * 
     * @return The name of the artist.
     */
    public String getArtistName() {
        return artistName;
    }

    /**
     * @brief Sets the name of the artist.
     * 
     * @param artistName The new name of the artist.
     */
    public void setArtistName(String artistName) {
        this.artistName = artistName;
    }

    /**
     * @brief Gets the set of collaborations for the artist.
     * 
     * @return A set containing the artist's collaborations.
     */
    public Set<Artist> getCollaborations() {
        return collaborations;
    }

    /**
     * @brief Adds a collaboration with another artist.
     * 
     * @param artist The artist to collaborate with.
     * 
     * @details If the provided artist is valid and not equal to this artist,
     * the collaboration is added mutually.
     */
    public void addCollaboration(Artist artist) {
        if (artist != null && !artist.equals(this)) {
            collaborations.add(artist);
            artist.getCollaborations().add(this);
        }
    }

    /**
     * @brief Removes a collaboration with another artist.
     * 
     * @param artist The artist to remove from collaborations.
     * 
     * @details If the provided artist is valid, the collaboration is removed mutually.
     */
    public void removeCollaboration(Artist artist) {
        if (artist != null) {
            collaborations.remove(artist);
            artist.getCollaborations().remove(this);
        }
    }

    /**
     * @brief Returns the name of the artist as a string.
     * 
     * @return The name of the artist.
     */
    @Override
    public String toString() {
        return artistName;
    }

    /**
     * @brief Checks if two artist objects are equal.
     * 
     * @param o The object to compare.
     * @return True if the artists are equal, otherwise false.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Artist artist = (Artist) o;

        return artistName.equalsIgnoreCase(artist.artistName);
    }

    /**
     * @brief Returns the hash code of the artist.
     * 
     * @return The hash code of the artist.
     */
    @Override
    public int hashCode() {
        return artistName.toLowerCase().hashCode();
    }
}

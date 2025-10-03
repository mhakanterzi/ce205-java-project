package com.valarmorghulis.music;

import java.io.Serializable;

/**
 * @class Genre
 * @brief Represents a music genre.
 *
 * @details This class stores the name of a music genre and provides
 * methods to get and set the genre name.
 */
class Genre implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * @brief The name of the music genre.
     */
    private String genreName;

    /**
     * @brief Constructor for the Genre class.
     * 
     * @param genreName The name of the music genre.
     */
    public Genre(String genreName) {
        this.genreName = genreName;
    }

    /**
     * @brief Gets the name of the music genre.
     * 
     * @return The name of the genre.
     */
    public String getGenreName() {
        return genreName;
    }

    /**
     * @brief Sets the name of the music genre.
     * 
     * @param genreName The new name of the genre.
     */
    public void setGenreName(String genreName) {
        this.genreName = genreName;
    }

    /**
     * @brief Returns the genre name as a string.
     * 
     * @return The name of the genre.
     */
    @Override
    public String toString() {
        return genreName;
    }
}

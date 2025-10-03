package com.valarmorghulis.music;

import java.io.Serializable;

/**
 * @class Song
 * @brief Represents a song with details such as name, artist, genre, album, and play count.
 *
 * @details This class manages song attributes and provides methods to access and modify them.
 * It also supports play count tracking and comparison based on the song name.
 */
public class Song implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * @brief The name of the song.
     */
    private String songName;

    /**
     * @brief The name of the artist who performed the song.
     */
    private String artistName;

    /**
     * @brief The genre of the song.
     */
    private String genreName;

    /**
     * @brief The album the song belongs to.
     */
    private String albumName;

    /**
     * @brief The number of times the song has been played.
     */
    private int playCount;

    /**
     * @brief Constructor for the Song class.
     * 
     * @param songName The name of the song.
     * @param artistName The name of the artist.
     * @param genreName The genre of the song.
     * @param albumName The album of the song.
     */
    public Song(String songName, String artistName, String genreName, String albumName) {
        this.songName = songName;
        this.artistName = artistName;
        this.genreName = genreName;
        this.albumName = albumName;
        this.playCount = 0; // Initial play count is 0
    }

    /**
     * @brief Constructor for the Song class without specifying the album.
     * 
     * @param songName The name of the song.
     * @param artistName The name of the artist.
     * @param genreName The genre of the song.
     */
    public Song(String songName, String artistName, String genreName) {
        this.songName = songName;
        this.artistName = artistName;
        this.genreName = genreName;
        this.playCount = 0; // Initial play count is 0
    }

    /**
     * @brief Retrieves the name of the song.
     * 
     * @return The name of the song.
     */
    public String getSongName() {
        return songName;
    }

    /**
     * @brief Retrieves the name of the artist.
     * 
     * @return The name of the artist.
     */
    public String getArtistName() {
        return artistName;
    }

    /**
     * @brief Retrieves the genre of the song.
     * 
     * @return The genre of the song.
     */
    public String getGenreName() {
        return genreName;
    }

    /**
     * @brief Retrieves the album of the song.
     * 
     * @return The album name.
     */
    public String getAlbumName() {
        return albumName;
    }

    /**
     * @brief Retrieves the play count of the song.
     * 
     * @return The number of times the song has been played.
     */
    public int getPlayCount() {
        return playCount;
    }

    /**
     * @brief Sets the name of the song.
     * 
     * @param songName The new name of the song.
     */
    public void setSongName(String songName) {
        this.songName = songName;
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
     * @brief Sets the genre of the song.
     * 
     * @param genreName The new genre of the song.
     */
    public void setGenreName(String genreName) {
        this.genreName = genreName;
    }

    /**
     * @brief Sets the album name of the song.
     * 
     * @param albumName The new album name.
     */
    public void setAlbumName(String albumName) {
        this.albumName = albumName;
    }

    /**
     * @brief Increments the play count of the song by one.
     */
    public void incrementPlayCount() {
        this.playCount++;
    }

    /**
     * @brief Sets the play count of the song.
     * 
     * @param playCount The new play count.
     */
    public void setPlayCount(int playCount) {
        this.playCount = playCount;
    }

    /**
     * @brief Returns a string representation of the song.
     * 
     * @return A formatted string with song details.
     */
    @Override
    public String toString() {
        return songName + " by " + artistName + " [" + albumName + "] - " + genreName + " (Plays: " + playCount + ")";
    }

    /**
     * @brief Checks if two songs are equal based on their name.
     * 
     * @param o The object to compare.
     * @return True if the songs have the same name, false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Song song = (Song) o;

        return songName.equalsIgnoreCase(song.songName);
    }

    /**
     * @brief Generates the hash code for the song based on its name.
     * 
     * @return The hash code of the song.
     */
    @Override
    public int hashCode() {
        return songName.toLowerCase().hashCode();
    }
}

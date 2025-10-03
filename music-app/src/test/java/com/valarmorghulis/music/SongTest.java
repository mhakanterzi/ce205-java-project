package com.valarmorghulis.music;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class SongTest {

    private Song songWith4Params;
    private Song songWith3Params;

    @Before
    public void setUp() {
        songWith4Params = new Song("Song1", "Artist1", "Genre1", "Album1");
        songWith3Params = new Song("Song2", "Artist2", "Genre2");
    }

    @Test
    public void testConstructorWith4Params() {
        assertEquals("Song1", songWith4Params.getSongName());
        assertEquals("Artist1", songWith4Params.getArtistName());
        assertEquals("Genre1", songWith4Params.getGenreName());
        assertEquals("Album1", songWith4Params.getAlbumName());
        // 4 paramlı yapıcıda playCount başlangıçta 0 olmalı
        assertEquals(0, songWith4Params.getPlayCount());
    }

    @Test
    public void testConstructorWith3Params() {
        assertEquals("Song2", songWith3Params.getSongName());
        assertEquals("Artist2", songWith3Params.getArtistName());
        assertEquals("Genre2", songWith3Params.getGenreName());
        // 3 paramlı yapıcıda albumName null olmalı
        assertNull(songWith3Params.getAlbumName());
        // 3 paramlı yapıcıda playCount başlangıçta 0 olmalı
        assertEquals(0, songWith3Params.getPlayCount());
    }

    @Test
    public void testGettersAndSetters() {
        // songWith4Params üstünde test ediyoruz
        songWith4Params.setSongName("NewSongName");
        songWith4Params.setArtistName("NewArtist");
        songWith4Params.setGenreName("NewGenre");
        songWith4Params.setAlbumName("NewAlbum");
        songWith4Params.setPlayCount(5);

        assertEquals("NewSongName", songWith4Params.getSongName());
        assertEquals("NewArtist", songWith4Params.getArtistName());
        assertEquals("NewGenre", songWith4Params.getGenreName());
        assertEquals("NewAlbum", songWith4Params.getAlbumName());
        assertEquals(5, songWith4Params.getPlayCount());
    }

    @Test
    public void testIncrementPlayCount() {
        assertEquals(0, songWith3Params.getPlayCount());
        songWith3Params.incrementPlayCount();
        assertEquals(1, songWith3Params.getPlayCount());
        songWith3Params.incrementPlayCount();
        assertEquals(2, songWith3Params.getPlayCount());
    }

    @Test
    public void testToString() {
        String expected = "Song1 by Artist1 [Album1] - Genre1 (Plays: 0)";
        assertEquals(expected, songWith4Params.toString());

        // 3 paramlı versiyon
        String expected3 = "Song2 by Artist2 [null] - Genre2 (Plays: 0)";
        assertEquals(expected3, songWith3Params.toString());
    }

    @Test
    public void testEquals_SameObject() {
        assertTrue(songWith4Params.equals(songWith4Params));
    }

    @Test
    public void testEquals_Null() {
        assertFalse(songWith4Params.equals(null));
    }

    @Test
    public void testEquals_DifferentClass() {
        assertFalse(songWith4Params.equals("Some String"));
    }

    @Test
    public void testEquals_DifferentSongName() {
        Song differentSongName = new Song("DifferentSong", "Artist1", "Genre1", "Album1");
        assertFalse(songWith4Params.equals(differentSongName));
    }

    @Test
    public void testEquals_SameSongNameDifferentCase() {
        // Aynı şarkı adı (case farklı), equals true dönmeli
        Song sameNameDifferentCase = new Song("song1", "ArtistX", "GenreX", "AlbumX");
        assertTrue(songWith4Params.equals(sameNameDifferentCase));
    }

    @Test
    public void testHashCode() {
        Song sameAs4Params = new Song("song1", "ArtistX", "GenreX", "AlbumX"); 
        // Şarkı adı "song1" ve "Song1" case-ignore yapıldığı için hashCode eşit olmalı
        assertEquals(songWith4Params.hashCode(), sameAs4Params.hashCode());

        Song differentSongName = new Song("DifferentSong", "Artist1", "Genre1", "Album1");
        assertNotEquals(songWith4Params.hashCode(), differentSongName.hashCode());
    }
}

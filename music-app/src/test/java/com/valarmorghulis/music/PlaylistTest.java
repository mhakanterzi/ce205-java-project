package com.valarmorghulis.music;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.List;

public class PlaylistTest {

    private Playlist playlist;

    @Before
    public void setUp() {
        playlist = new Playlist("MyPlaylist");
    }

    @Test
    public void testConstructor() {
        assertEquals("MyPlaylist", playlist.getName());
        assertNotNull(playlist.getSongs());
        assertTrue(playlist.getSongs().isEmpty());
    }

    @Test
    public void testGettersAndSetters() {
        // Playlist adını değiştirme
        playlist.setName("NewPlaylist");
        assertEquals("NewPlaylist", playlist.getName());

        // Şarkı listesini değiştirme
        List<Song> songs = new ArrayList<>();
        songs.add(new Song("Song1", "Artist1", "Genre1", "Album1"));
        songs.add(new Song("Song2", "Artist2", "Genre2"));

        playlist.setSongs(songs);
        assertEquals(2, playlist.getSongs().size());

        // Beklenen Song nesneleri listede var mı?
        assertEquals("Song1", playlist.getSongs().get(0).getSongName());
        assertEquals("Song2", playlist.getSongs().get(1).getSongName());
    }

    @Test
    public void testToString() {
        // Başlangıçta MyPlaylist (0 songs)
        String expected = "MyPlaylist (0 songs)";
        assertEquals(expected, playlist.toString());

        // Listeye şarkı ekleyip tekrar kontrol edelim
        List<Song> songs = new ArrayList<>();
        songs.add(new Song("Song1", "Artist1", "Genre1"));
        playlist.setSongs(songs);

        String expectedAfterAdd = "MyPlaylist (1 songs)";
        assertEquals(expectedAfterAdd, playlist.toString());
    }

    @Test
    public void testEquals_SameObject() {
        assertTrue(playlist.equals(playlist));
    }

    @Test
    public void testEquals_Null() {
        assertFalse(playlist.equals(null));
    }

    @Test
    public void testEquals_DifferentClass() {
        assertFalse(playlist.equals("Some String"));
    }

    @Test
    public void testEquals_DifferentName() {
        Playlist differentPlaylist = new Playlist("AnotherPlaylist");
        assertFalse(playlist.equals(differentPlaylist));
    }

    @Test
    public void testEquals_SameNameDifferentCase() {
        Playlist sameNameDifferentCase = new Playlist("myplaylist"); 
        // equalsIgnoreCase kullanılmalı, bu yüzden true bekleniyor
        assertTrue(playlist.equals(sameNameDifferentCase));
    }

    @Test
    public void testHashCode() {
        Playlist sameAsPlaylist = new Playlist("MyPlaylist");
        // Aynı ad case-ignore olduğundan hashCode aynı olmalı
        assertEquals(playlist.hashCode(), sameAsPlaylist.hashCode());

        Playlist differentPlaylist = new Playlist("DifferentPlaylist");
        assertNotEquals(playlist.hashCode(), differentPlaylist.hashCode());
    }
}

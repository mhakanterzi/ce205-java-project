package com.valarmorghulis.music;

import org.junit.*;
import static org.junit.Assert.*;

import java.io.File;
import java.util.Collection;

public class PlaylistManagerTest {

    private static final String PLAYLIST_FILE = "Playlists.bin";
    private PlaylistManager playlistManager;

    @Before
    public void setUp() {
        // Her test öncesi Playlists.bin dosyasını silerek temiz başlıyoruz
        File f = new File(PLAYLIST_FILE);
        if (f.exists()) {
            f.delete();
        }

        // Test etmek istediğimiz sınıf
        playlistManager = new PlaylistManager();
    }

    @After
    public void tearDown() {
        // Test bitince yine Playlists.bin dosyasını siliyoruz (temiz durum)
        File f = new File(PLAYLIST_FILE);
        if (f.exists()) {
            f.delete();
        }
    }

    /**
     * 1) İlk oluşturulduğunda (dosya yoksa) boş bir HashMap dönmeli
     */
    @Test
    public void testConstructor_NoFile() {
        // Boş mu?
        Collection<Playlist> allPlaylists = playlistManager.getAllPlaylists();
        assertNotNull(allPlaylists);
        assertTrue(allPlaylists.isEmpty());
    }

    /**
     * 2) addPlaylist - Geçersiz durumlar (null, boş, zaten var olan)
     */
    @Test
    public void testAddPlaylist_InvalidCases() {
        // null
        assertFalse(playlistManager.addPlaylist(null));

        // boş
        assertFalse(playlistManager.addPlaylist("  "));

        // normal bir playlist ekleyelim
        assertTrue(playlistManager.addPlaylist("MyList"));
        // tekrar eklemeye çalışırsak (case-insensitive olarak "mylist") false olmalı
        assertFalse(playlistManager.addPlaylist("mylist"));
    }

    /**
     * 3) addPlaylist - Başarılı ekleme
     */
    @Test
    public void testAddPlaylist_Success() {
        assertTrue(playlistManager.addPlaylist("RockList"));
        // Kaydedildi mi? Tekrar getAllPlaylists() ile kontrol edelim
        Collection<Playlist> all = playlistManager.getAllPlaylists();
        assertEquals(1, all.size());

        // Eklenen playlist orada var mı?
        Playlist p = all.iterator().next();
        assertEquals("RockList", p.getName());
    }

    /**
     * 4) removePlaylist - var / yok
     */
    @Test
    public void testRemovePlaylist() {
        // Önce bir playlist ekleyelim
        playlistManager.addPlaylist("RemoveMe");
        
        // var olanı sil
        assertTrue(playlistManager.removePlaylist("RemoveMe"));
        // tekrar silmeye çalışırsak false
        assertFalse(playlistManager.removePlaylist("RemoveMe"));
        // Artık listede yok
        assertTrue(playlistManager.getAllPlaylists().isEmpty());
    }

    /**
     * 5) updatePlaylist - null kontrolleri
     *    (oldName veya updatedPlaylist null ise false)
     */
    @Test
    public void testUpdatePlaylist_NullCases() {
        // oldName null
        assertFalse(playlistManager.updatePlaylist(null, new Playlist("Any")));
        // updatedPlaylist null
        assertFalse(playlistManager.updatePlaylist("Old", null));
    }

    /**
     * 6) updatePlaylist - yeni isim farklı ama zaten var
     */
    @Test
    public void testUpdatePlaylist_NameAlreadyExists() {
        // 2 playlist ekleyelim
        playlistManager.addPlaylist("ListA");
        playlistManager.addPlaylist("ListB");

        // "ListA" -> "ListB" yapmak istersek (ListB zaten var) => false
        Playlist updated = new Playlist("ListB"); // newName = "ListB"
        assertFalse(playlistManager.updatePlaylist("ListA", updated));
    }

    /**
     * 7) updatePlaylist - başarılı akış
     *    - "OldList" -> "NewList"
     */
    @Test
    public void testUpdatePlaylist_Success() {
        // "OldList" ekleyelim
        playlistManager.addPlaylist("OldList");
        // Şimdi "OldList" adını "NewList" yapacağız
        Playlist updated = new Playlist("NewList");
        // updatePlaylist( oldName="OldList", updatedPlaylist="NewList" )
        assertTrue(playlistManager.updatePlaylist("OldList", updated));

        // Artık "OldList" yok, "NewList" var
        assertEquals(1, playlistManager.getAllPlaylists().size());
        Playlist found = playlistManager.getAllPlaylists().iterator().next();
        assertEquals("NewList", found.getName());
    }

    /**
     * 8) getAllPlaylists
     */
    @Test
    public void testGetAllPlaylists() {
        // Başlangıçta boş
        assertTrue(playlistManager.getAllPlaylists().isEmpty());

        // Ekleyelim
        playlistManager.addPlaylist("List1");
        playlistManager.addPlaylist("List2");
        playlistManager.addPlaylist("List3");

        Collection<Playlist> all = playlistManager.getAllPlaylists();
        assertEquals(3, all.size());
    }
}

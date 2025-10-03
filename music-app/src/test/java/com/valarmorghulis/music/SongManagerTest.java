package com.valarmorghulis.music;

import org.junit.*;
import static org.junit.Assert.*;

import java.io.File;
import java.io.IOException;
import java.util.Collection;

public class SongManagerTest {

    private SongManager songManager;
    private static final String SONG_FILE = "Songs.bin";

    @Before
    public void setUp() {
        // 1) Her test öncesi "Songs.bin" dosyasını silerek temiz başlıyoruz.
        File f = new File(SONG_FILE);
        if (f.exists()) {
            f.delete();
        }
        // 2) SongManager oluştur
        songManager = new SongManager();
    }

    @After
    public void tearDown() {
        // Test bitince yine dosyayı sil
        File f = new File(SONG_FILE);
        if (f.exists()) {
            f.delete();
        }
    }

    /**
     * 1) Boş dosya (loadSongs) durumunda tablo boş başlar
     */
    @Test
    public void testLoadSongs_EmptyFile() {
        // Yeni oluşturulan SongManager, file yoksa boş tablo ile başlar
        Collection<Song> allSongs = songManager.getAllSongs();
        assertNotNull(allSongs);
        assertTrue(allSongs.isEmpty());
    }

    /**
     * 2) addSong: aynı isimli şarkı tekrar eklenmeye çalışılırsa false
     */
    @Test
    public void testAddSong_Duplicate() {
        Song song1 = new Song("SongA", "ArtistA", "GenreA", "AlbumA");
        assertTrue(songManager.addSong(song1));
        // Aynı isim (case-insensitive)
        assertFalse(songManager.addSong(song1));  // Yine SongA eklemeye çalışmak
    }

    /**
     * 3) addSong: başarılı ekleme
     */
    @Test
    public void testAddSong_Success() {
        Song song = new Song("MySong", "ArtistX", "GenreX", "AlbumX");
        assertTrue(songManager.addSong(song));

        // Disk'e kaydedildiğini doğrulamak için getAllSongs veya getSongName ile tekrar kontrol
        Collection<Song> all = songManager.getAllSongs();
        assertEquals(1, all.size());
        assertEquals("MySong", all.iterator().next().getSongName());
    }

    /**
     * 4) removeSong: var / yok
     */
    @Test
    public void testRemoveSong() {
        // Önce ekle
        songManager.addSong(new Song("RemSong", "ArtistR", "GenreR", "AlbumR"));
        // Şimdi sil
        assertTrue(songManager.removeSong("RemSong"));
        // Tekrar silmeye çalışırsak false
        assertFalse(songManager.removeSong("RemSong"));
        // Tabloda artık yok
        assertTrue(songManager.getAllSongs().isEmpty());
    }

    /**
     * 5) updateSong: yeni isim zaten kullanılıyorsa / normal akış
     */
    @Test
    public void testUpdateSong() {
        // 2 şarkı ekleyelim
        songManager.addSong(new Song("OldName", "ArtistA", "GenreA", "AlbumA"));
        songManager.addSong(new Song("OtherSong", "ArtistB", "GenreB", "AlbumB"));

        // updateSong: "OldName" -> "OtherSong" (bu isim zaten var => false)
        Song updated = new Song("OtherSong", "ArtistX", "GenreX", "AlbumX");
        assertFalse(songManager.updateSong("OldName", updated));

        // updateSong: "OldName" -> "NewName" (başarılı)
        Song updated2 = new Song("NewName", "ArtistZ", "GenreZ", "AlbumZ");
        assertTrue(songManager.updateSong("OldName", updated2));

        // Artık "OldName" yok, "NewName" var
        assertNull(songManager.getAllSongs().stream()
                     .filter(s -> "OldName".equals(s.getSongName()))
                     .findAny().orElse(null));

        // "NewName" var
        Song foundNew = songManager.getAllSongs().stream()
                          .filter(s -> "NewName".equals(s.getSongName()))
                          .findFirst().orElse(null);
        assertNotNull(foundNew);
        assertEquals("ArtistZ", foundNew.getArtistName());
    }

    /**
     * 6) playSong
     */
    @Test
    public void testPlaySong() {
        Song s = new Song("PlaySong", "ArtistP", "GenreP", "AlbumP");
        songManager.addSong(s);
        assertEquals(0, s.getPlayCount());

        // Şarkıyı çal
        assertTrue(songManager.playSong("PlaySong"));
        assertEquals(1, s.getPlayCount());
        // Var olmayan şarkı
        assertFalse(songManager.playSong("NoSuchSong"));
    }

    /**
     * 7) compressSongName / decompressSongName
     */
    @Test
    public void testCompression_Decompression() throws IOException {
        String original = "Hello World";
        byte[] compressed = songManager.compressSongName(original);
        assertNotNull(compressed);
        assertTrue(compressed.length > 0);

        String decompressed = songManager.decompressSongName(compressed);
        assertEquals(original, decompressed);
    }

    /**
     * 8) saveCompressedSongs / loadCompressedSongs
     *    - Şarkıları ekleyip, "saveCompressedSongs" metodu ile ismini sıkıştırarak kaydedelim.
     *      Ardından "loadCompressedSongs" çağırarak tabloya de-sıkıştırılmış isimleri geri okuyalım.
     */
    @Test
    public void testSaveAndLoadCompressedSongs() {
        // 1) Şarkılar ekle
        songManager.addSong(new Song("Compressed1", "ArtistC1", "GenreC1", "AlbumC1"));
        songManager.addSong(new Song("Compressed2", "ArtistC2", "GenreC2", "AlbumC2"));

        // 2) Sıkıştırarak kaydet
        songManager.saveCompressedSongs();

        // 3) Tablodaki isimler normal hâlâ, ama kaydedilen "Songs.bin" dosyasında 
        //    isimler compressed olarak saklandı.
        //    Biz tabloyu sıfırlayıp "loadCompressedSongs()" çağırarak 
        //    diskteki compressed veriyi yüklemeyi test edebiliriz.
        
        // Tablomuzu sıfırlayalım (farklı SongManager instance veya tabloyu yeniden new'leyelim).
        // Kolaylık olsun diye, var olan manager üzerinde tabloyu silip, 
        // ama test mantığına göre en güzeli "new SongManager()" yapmak. 
        // Fakat new yaptığımızda setUp() -> dosyayı siler. Bunu aşmak için 
        // simdi "loadCompressedSongs" doğrudan çağıralım (aynı instance).
        
        // Mevcut tabloyu "loadCompressedSongs" tekrar okuyor:
        songManager.loadCompressedSongs();

        // 4) Sıkıştırılmış isimler açıldıktan sonra, Song ismi orijinaliyle güncellenmiş olmalı
        Song s1 = songManager.getAllSongs().stream()
                   .filter(s -> s.getSongName().equals("Compressed1"))
                   .findFirst().orElse(null);
        Song s2 = songManager.getAllSongs().stream()
                   .filter(s -> s.getSongName().equals("Compressed2"))
                   .findFirst().orElse(null);

        // Her iki şarkı da tabloya "compressed" olarak kaydedilip 
        // "decompressed" olarak geri yüklendi
        assertNotNull(s1);
        assertNotNull(s2);
        assertEquals("Compressed1", s1.getSongName());
        assertEquals("Compressed2", s2.getSongName());
    }
}

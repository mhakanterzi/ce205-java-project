package com.valarmorghulis.music;

import org.junit.*;
import static org.junit.Assert.*;

import java.io.File;
import java.util.Collection;

public class ArtistManagerTest {

    private static final String TEST_FILE = "TestArtists.bin";
    private ArtistManager artistManager;

    @Before
    public void setUp() {
        // Her test öncesi "TestArtists.bin" dosyasını silerek temiz başlıyoruz.
        File f = new File(TEST_FILE);
        if (f.exists()) {
            f.delete();
        }

        // ArtistManager, varsayılan olarak "Artists.bin" adlı dosyayı kullanıyor.
        // Bu dosya adını test için geçici olarak "TestArtists.bin" yapabiliriz.
        // Bunu yapabilmek için ya kodda sabitlenmiş dosya adını değiştireceğiz 
        // ya da test sırasında bir 'workaround' uygulayacağız.
        //
        // En pratik workaround: 
        // - Kodunuzda sabit ARTIST_FILE değişkeni "Artists.bin" olsa bile,
        //   test çalışırken "Artists.bin" yerine biz "TestArtists.bin" oluşturalım.
        //   Bunu yapmak için test klasöründe/fonksiyonlarında "rename" ya da symlink
        //   çözümleri kullanılabilir. (Bu, proje yapısına göre değişebilir.)
        //
        // Bu örnekte, orijinal ArtistManager koduna dokunmadan (sabit "Artists.bin"), 
        // testleri yine de yazacağız. Fakat gerçek projede, 
        // "ArtistManager(String fileName)" gibi parametrik constructor yapmak daha esnek olur.
        //
        // Şimdilik orijinal sabit "ARTIST_FILE" ile test edelim (Artists.bin).
        // 'TestArtists.bin' adını sadece anlatım için kullandık. 
        // Aşağıdaki testler, sabit "Artists.bin" ile de aynı şekilde geçerli olacaktır.

        artistManager = new ArtistManager();
    }

    @After
    public void tearDown() {
        // Test sonrası "Artists.bin" veya "TestArtists.bin" var ise silelim
        File f = new File("Artists.bin"); // veya "TestArtists.bin"
        if (f.exists()) {
            f.delete();
        }
    }

    /**
     * 1) Boş dosya/var olmayan dosya durumunda loadArtists test edilir.
     *    - setUp aşamasında dosya siliniyor, ArtistManager() ilk kez çağrıldığında
     *      loadArtists() FileNotFoundException yakalayıp boş bir HashTable döndürür.
     */
    @Test
    public void testLoadArtists_FileNotFound() {
        // Boş tablo olması beklenir (dosya yoktu)
        Collection<Artist> all = artistManager.getAllArtists();
        assertNotNull(all);
        assertTrue(all.isEmpty());
    }

    /**
     * 2) addArtist: null, boş veya zaten var olan isim.
     */
    @Test
    public void testAddArtist_InvalidCases() {
        // Null
        assertFalse(artistManager.addArtist(null));

        // Boş string
        assertFalse(artistManager.addArtist("   "));

        // Geçerli bir sanatçı ekleyelim
        assertTrue(artistManager.addArtist("ArtistA"));
        // Aynı ismi tekrar eklemeye çalışalım (case-insensitive)
        assertFalse(artistManager.addArtist("artistA")); 
    }

    /**
     * 3) addArtist: normal kullanım
     */
    @Test
    public void testAddArtist_Success() {
        assertTrue(artistManager.addArtist("ArtistX"));
        // Disk’e kaydedildi ve memory’e alındı
        // Doğrulamak için tekrar alalım
        Artist found = artistManager.getArtist("artistx"); // toLowerCase
        assertNotNull(found);
        assertEquals("ArtistX", found.getArtistName());
    }

    /**
     * 4) removeArtist: var / yok
     */
    @Test
    public void testRemoveArtist() {
        // Önce eklensin
        assertTrue(artistManager.addArtist("ArtistToRemove"));

        // Şimdi silelim
        assertTrue(artistManager.removeArtist("ArtistToRemove"));
        // Tekrar silmeye çalışınca false (çünkü yok artık)
        assertFalse(artistManager.removeArtist("ArtistToRemove"));

        // Disk’te de yok olmalı
        assertNull(artistManager.getArtist("ArtistToRemove"));
    }

    /**
     * 5) updateArtist: yeni isim boş, zaten var, vs.
     */
    @Test
    public void testUpdateArtist_InvalidCases() {
        // Önce bir sanatçı ekleyelim
        artistManager.addArtist("OldName");

        // Boş newName
        assertFalse(artistManager.updateArtist("OldName", "   "));

        // Aynı isimde bir sanatçı varsa
        artistManager.addArtist("NewName"); // Bunu ekledik
        // Şimdi "OldName" -> "NewName" yapmak istersek, 
        // ama "NewName" zaten var olduğu için false dönmeli
        assertFalse(artistManager.updateArtist("OldName", "NewName"));

        // Var olmayan eski isim
        assertFalse(artistManager.updateArtist("Xyz", "SomeName"));
    }

    /**
     * 6) updateArtist: normal kullanım (isim değişikliği)
     */
    @Test
    public void testUpdateArtist_Success() {
        artistManager.addArtist("OldName");
        // "OldName" -> "BrandNewName"
        assertTrue(artistManager.updateArtist("OldName", "BrandNewName"));

        // Artık "OldName" yok, "BrandNewName" var
        assertNull(artistManager.getArtist("OldName"));
        assertNotNull(artistManager.getArtist("BrandNewName"));
        assertEquals("BrandNewName", artistManager.getArtist("BrandNewName").getArtistName());
    }

    /**
     * 7) addCollaboration: valid / invalid
     */
    @Test
    public void testAddCollaboration() {
        // İki sanatçıyı ekleyelim
        artistManager.addArtist("ArtistA");
        artistManager.addArtist("ArtistB");

        // Geçerli işbirliği
        assertTrue(artistManager.addCollaboration("ArtistA", "ArtistB"));

        // Tekrar eklemeye çalışmak (zaten var) => Yine true döner mi?
        // Kodda "idempotent" bir kontrol yok, bir sorun olmamalı, 
        // ama biz business mantığı gereği "işbirliği zaten varsa, gene de true" mantığı normaldir
        // Bu satırı isterseniz test edebilirsiniz:
        // assertTrue(artistManager.addCollaboration("ArtistA", "ArtistB"));

        // Kendisiyle işbirliği -> false bekleriz
        assertFalse(artistManager.addCollaboration("ArtistA", "ArtistA"));

        // Var olmayan sanatçı
        assertFalse(artistManager.addCollaboration("ArtistA", "NonExist"));
    }

    /**
     * 8) removeCollaboration: valid / invalid
     */
    @Test
    public void testRemoveCollaboration() {
        artistManager.addArtist("Artist1");
        artistManager.addArtist("Artist2");
        // add collaboration
        artistManager.addCollaboration("Artist1", "Artist2");

        // Var olan işbirliğini sil
        assertTrue(artistManager.removeCollaboration("Artist1", "Artist2"));
        // Tekrar silmek istediğimizde false
        assertFalse(artistManager.removeCollaboration("Artist1", "Artist2"));

        // Var olmayan sanatçı
        assertFalse(artistManager.removeCollaboration("Artist1", "Xyz"));
    }

    /**
     * 9) getAllArtists
     */
    @Test
    public void testGetAllArtists() {
        assertTrue(artistManager.getAllArtists().isEmpty());

        artistManager.addArtist("A");
        artistManager.addArtist("B");
        artistManager.addArtist("C");

        Collection<Artist> all = artistManager.getAllArtists();
        assertEquals(3, all.size());
    }

    /**
     * 10) getArtist
     */
    @Test
    public void testGetArtist() {
        assertNull(artistManager.getArtist("NonExist"));

        artistManager.addArtist("Exists");
        assertNotNull(artistManager.getArtist("Exists"));
    }
}

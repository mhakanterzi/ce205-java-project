package com.valarmorghulis.music;

import org.junit.*;
import static org.junit.Assert.*;

import java.io.File;
import java.util.Collection;

public class GenreManagerTest {

    private static final String TEST_FILE = "TestGenres.bin";
    private GenreManager genreManager;

    @Before
    public void setUp() {
        // Her test öncesi "Genres.bin" veya "TestGenres.bin" dosyasını silerek temiz başlıyoruz.
        // Kodunuzda sabit "GENRE_FILE = 'Genres.bin'" var. 
        // Gerçek projede parametreli constructor ile "TestGenres.bin" kullanılmasını isterdik.
        // Burada, "Genres.bin" adını silerek ilerleyeceğiz.
        File f = new File("Genres.bin"); 
        if (f.exists()) {
            f.delete();
        }

        genreManager = new GenreManager(); 
    }

    @After
    public void tearDown() {
        // Test sonrası dosya silinerek diğer testlere temiz ortam bırakılır
        File f = new File("Genres.bin"); 
        if (f.exists()) {
            f.delete();
        }
    }

    /**
     * 1) Boş dosya/var olmayan dosya durumunda loadGenres test edilir.
     *    - setUp aşamasında dosya siliniyor, GenreManager ilk kez çağrıldığında
     *      loadGenres() FileNotFoundException yakalayıp boş bir HashTable döndürür.
     */
    @Test
    public void testLoadGenres_FileNotFound() {
        // Yeni oluşturulan manager boş tabloya sahip olmalı
        Collection<Genre> allGenres = genreManager.getAllGenres();
        assertNotNull(allGenres);
        assertTrue(allGenres.isEmpty());
    }

    /**
     * 2) addGenre: null, boş veya zaten var olan isim.
     */
    @Test
    public void testAddGenre_InvalidCases() {
        // Null
        assertFalse(genreManager.addGenre(null));

        // Boş string
        assertFalse(genreManager.addGenre("   "));

        // Geçerli bir tür ekleyelim
        assertTrue(genreManager.addGenre("Rock"));
        // Aynı ismi tekrar eklemeye çalışalım (case-insensitive)
        assertFalse(genreManager.addGenre("rock")); 
    }

    /**
     * 3) addGenre: normal kullanım
     */
    @Test
    public void testAddGenre_Success() {
        assertTrue(genreManager.addGenre("Pop"));
        // Disk’e kaydedildi ve memory’e alındı
        // Doğrulamak için tekrar alalım
        Genre found = genreManager.getGenre("pop"); // case-insensitive
        assertNotNull(found);
        assertEquals("Pop", found.getGenreName());
    }

    /**
     * 4) removeGenre: var / yok
     */
    @Test
    public void testRemoveGenre() {
        // Önce ekleyelim
        assertTrue(genreManager.addGenre("Jazz"));

        // Şimdi silelim
        assertTrue(genreManager.removeGenre("Jazz"));
        // Tekrar silmeye çalışınca false (çünkü yok artık)
        assertFalse(genreManager.removeGenre("Jazz"));

        // Disk’te de yok olmalı
        assertNull(genreManager.getGenre("Jazz"));
    }

    /**
     * 5) updateGenre: yeni isim boş, zaten var, vb.
     */
    @Test
    public void testUpdateGenre_InvalidCases() {
        // Önce bir tür ekleyelim
        genreManager.addGenre("OldGenre");

        // Boş newName
        assertFalse(genreManager.updateGenre("OldGenre", "   "));

        // Aynı isimde bir tür varsa
        genreManager.addGenre("NewGenre"); // Bunu ekledik
        // Şimdi "OldGenre" -> "NewGenre" yapmak istersek, 
        // ama "NewGenre" zaten var olduğu için false dönmeli
        assertFalse(genreManager.updateGenre("OldGenre", "NewGenre"));

        // Var olmayan eski isim
        assertFalse(genreManager.updateGenre("XYZ", "AnyName"));
    }

    /**
     * 6) updateGenre: normal kullanım
     */
    @Test
    public void testUpdateGenre_Success() {
        genreManager.addGenre("Classic");
        // "Classic" -> "Classical"
        assertTrue(genreManager.updateGenre("Classic", "Classical"));

        // Artık "Classic" yok, "Classical" var
        assertNull(genreManager.getGenre("Classic"));
        assertNotNull(genreManager.getGenre("Classical"));
        assertEquals("Classical", genreManager.getGenre("Classical").getGenreName());
    }

    /**
     * 7) getAllGenres
     */
    @Test
    public void testGetAllGenres() {
        assertTrue(genreManager.getAllGenres().isEmpty());

        genreManager.addGenre("Rock");
        genreManager.addGenre("Pop");
        genreManager.addGenre("Jazz");

        Collection<Genre> all = genreManager.getAllGenres();
        assertEquals(3, all.size());
    }

    /**
     * 8) getGenre
     */
    @Test
    public void testGetGenre() {
        assertNull(genreManager.getGenre("DoesNotExist"));

        genreManager.addGenre("EDM");
        assertNotNull(genreManager.getGenre("EDM"));
    }
}

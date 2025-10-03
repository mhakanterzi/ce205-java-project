package com.valarmorghulis.music;

import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class KMPAlgorithmTest {

    private KMPAlgorithm kmp;

    @Before
    public void setUp() {
        kmp = new KMPAlgorithm();
    }

    /**
     * 1) Boş desen (pattern) durumu
     *    - Metot, boş desen için arama yapmaz ve boş sonuç döndürür.
     */
    @Test
    public void testKMPSearch_EmptyPattern() {
        String text = "Some random text.";
        String pattern = "";

        List<Integer> result = kmp.KMPSearch(text, pattern);
        assertTrue(result.isEmpty());
    }

    /**
     * 2) Desenin text içinde bulunamadığı durum
     *    - Sonuç listesi boş döner.
     */
    @Test
    public void testKMPSearch_NoMatch() {
        String text = "Hello World";
        String pattern = "XYZ";

        List<Integer> result = kmp.KMPSearch(text, pattern);
        assertTrue(result.isEmpty());
    }

    /**
     * 3) Desenin tek bir kez bulunması
     *    - Bir sonuç döner, indeksi kontrol edilir.
     */
    @Test
    public void testKMPSearch_SingleMatch() {
        String text = "Hello World";
        String pattern = "World";

        List<Integer> result = kmp.KMPSearch(text, pattern);
        // "World" 6. indeksten başlar
        assertEquals(1, result.size());
        assertEquals(6, (int) result.get(0));
    }

    /**
     * 4) Desenin birden fazla kez bulunması
     *    - Sonuç listesi birden fazla indekse sahip olur.
     */
    @Test
    public void testKMPSearch_MultipleMatches() {
        String text = "ABABABA";
        String pattern = "ABA";

        // text: A B A B A B A
        // idx:  0 1 2 3 4 5 6
        // "ABA" şu indekslerde başlar: 0, 2, 4
        List<Integer> result = kmp.KMPSearch(text, pattern);
        assertEquals(3, result.size());
        assertEquals(0, (int) result.get(0));
        assertEquals(2, (int) result.get(1));
        assertEquals(4, (int) result.get(2));
    }

    /**
     * 5) Desenin tekrar eden karakterlerden oluşması
     *    - computeLPSArray metodu kapsamlı test edilir.
     */
    @Test
    public void testKMPSearch_RepetitivePattern() {
        String text = "AAAAAA";
        String pattern = "AAA";

        // text = A A A A A A
        // idx : 0 1 2 3 4 5
        // "AAA" şuralarda bulunur: 0, 1, 2, 3
        List<Integer> result = kmp.KMPSearch(text, pattern);
        assertEquals(4, result.size());
        assertEquals(0, (int) result.get(0));
        assertEquals(1, (int) result.get(1));
        assertEquals(2, (int) result.get(2));
        assertEquals(3, (int) result.get(3));
    }

    /**
     * 6) Desen, metnin başında ve sonunda tekrarlanıyorsa
     *    - Hem baştaki hem sondaki eşleşmeler doğrulanmalı.
     */
    @Test
    public void testKMPSearch_PatternAtBeginAndEnd() {
        String text = "test123 middle 123test";
        // pattern hem başta "test" (index 0) hem de sonda "test" (index 18)
        String pattern = "test";

        List<Integer> result = kmp.KMPSearch(text, pattern);
        assertEquals(2, result.size());
        assertEquals(0, (int) result.get(0));   // "test" başlıyor
        assertEquals(18, (int) result.get(1));  // "test" sondaki index
    }

    /**
     * 7) Desenin metnin tamamıyla eşleşmesi
     *    - Tek eşleşme (index 0) döner.
     */
    @Test
    public void testKMPSearch_FullStringMatch() {
        String text = "onlyonepattern";
        String pattern = "onlyonepattern";

        List<Integer> result = kmp.KMPSearch(text, pattern);
        assertEquals(1, result.size());
        // 0. indeks (tüm text'i kapsıyor)
        assertEquals(0, (int) result.get(0));
    }

    /**
     * 8) Boş text durumunda (pattern boş değil)
     *    - Eşleşme olmaz, sonuç listesi boş.
     */
    @Test
    public void testKMPSearch_EmptyText() {
        String text = "";
        String pattern = "nonEmpty";

        List<Integer> result = kmp.KMPSearch(text, pattern);
        assertTrue(result.isEmpty());
    }

    /**
     * 9) Pattern ile text aynı uzunlukta, kısmi eşleşme
     *    - Sadece tamamen eşleşirse sonuç dönecek.
     */
    @Test
    public void testKMPSearch_SameLengthPartial() {
        String text = "abcdef";
        String pattern = "abcdeg";
        // Tek fark son harf
        List<Integer> result = kmp.KMPSearch(text, pattern);
        assertTrue(result.isEmpty());  // Eşleşme yok
    }
}

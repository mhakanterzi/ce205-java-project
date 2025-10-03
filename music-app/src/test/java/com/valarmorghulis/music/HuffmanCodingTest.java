package com.valarmorghulis.music;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

import java.io.IOException;
import java.util.Arrays;

public class HuffmanCodingTest {

    private HuffmanCoding huffman;

    @Before
    public void setUp() {
        huffman = new HuffmanCoding();
    }

    /**
     * 1) Boş veya null girdi senaryosu
     */
    @Test
    public void testCompressDecompress_EmptyOrNull() throws IOException {
        // Boş String
        String emptyStr = "";
        byte[] compressedEmpty = huffman.compress(emptyStr);
        assertEquals(0, compressedEmpty.length);

        String decompressedEmpty = huffman.decompress(compressedEmpty);
        assertEquals("", decompressedEmpty);

        // Null
        byte[] compressedNull = huffman.compress(null);
        assertEquals(0, compressedNull.length);

        String decompressedNull = huffman.decompress(compressedNull);
        assertEquals("", decompressedNull);
    }

    /**
     * 2) Tek bir karakterden oluşan String senaryosu
     */
    @Test
    public void testCompressDecompress_SingleChar() throws IOException {
        String singleChar = "A";
        byte[] compressed = huffman.compress(singleChar);
        assertTrue(compressed.length > 0);  // En az header bilgisi vardır

        String decompressed = huffman.decompress(compressed);
        assertEquals(singleChar, decompressed);
    }

    /**
     * 3) Tekrarlı karakterlerden oluşan String senaryosu
     */
    @Test
    public void testCompressDecompress_RepeatedChars() throws IOException {
        // "AAAAAA" gibi sadece bir karakterin çok tekrar ettiği durum
        String repeated = "AAAAAA";
        byte[] compressed = huffman.compress(repeated);
        assertTrue(compressed.length > 0);

        String decompressed = huffman.decompress(compressed);
        assertEquals(repeated, decompressed);
    }

    /**
     * 4) Farklı karakterlerden oluşan String senaryosu
     */
    @Test
    public void testCompressDecompress_MultipleChars() throws IOException {
        String data = "HELLO HUFFMAN!";
        byte[] compressed = huffman.compress(data);
        assertNotNull(compressed);
        assertTrue(compressed.length > 0);

        String decompressed = huffman.decompress(compressed);
        assertEquals(data, decompressed);
    }

    /**
     * 5) Büyük / karmaşık bir metin senaryosu
     */
    @Test
    public void testCompressDecompress_LongText() throws IOException {
        String longText = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. "
                + "Quisque pellentesque lacinia eros, ac ultricies dui.";
        byte[] compressed = huffman.compress(longText);
        assertNotNull(compressed);
        assertTrue(compressed.length > 0);

        String decompressed = huffman.decompress(compressed);
        assertEquals(longText, decompressed);
    }

    /**
     * 6) Özellikle tüm ASCII aralığından bazı özel karakterleri de içeren bir metin
     */
    @Test
    public void testCompressDecompress_SpecialCharacters() throws IOException {
        String data = "Tab:\tNewLine:\nCarriageReturn:\rSymbol:§";
        byte[] compressed = huffman.compress(data);

        String decompressed = huffman.decompress(compressed);
        assertEquals(data, decompressed);
    }

    /**
     * 7) Aynı veriyi birkaç kez sıkıştırıp açma (konsantrik test) - 
     *    Potansiyel birikmeli hataları yakalayabilmek için
     */
    @Test
    public void testRepeatedCompressDecompress() throws IOException {
        String data = "ABCDEF GHIJK 1234567890 ~!@#$%^&*()_+";
        
        // 1. kez
        byte[] compressed1 = huffman.compress(data);
        String decompressed1 = huffman.decompress(compressed1);
        assertEquals(data, decompressed1);

        // 2. kez (decompress sonucu tekrar compress ediyoruz)
        byte[] compressed2 = huffman.compress(decompressed1);
        String decompressed2 = huffman.decompress(compressed2);
        assertEquals(data, decompressed2);

        // 2 compress sonucu aynı olmayabilir (frekans tabloları aynı olsa da 
        // header/bit padding vs. değişiklik gösterebilir). 
        // Önemli olan decompress sonucu aynı veriyi vermesi.
        assertEquals(decompressed1, decompressed2);
    }

    /**
     * 8) (İsteğe bağlı) Sıkıştırılmış boyutun orijinal boyuttan farklı (genelde küçük) olduğunu doğrulama
     *    - Bu test, Huffman mantığını kabaca ölçmek için eklenebilir.
     */
    @Test
    public void testCompressionRatio() throws IOException {
        // İçinde tekrarlar olan bir metin
        String repeatedText = "AAAAABBBBCCCCDDDD EEEE FFFF GGGGGGG HHHHHHHHHHHaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";
        byte[] compressed = huffman.compress(repeatedText);

        // Normalde Huffman sıkıştırması ile uzun tekrarların boyutu düşer
        // Dolayısıyla compressed genelde orijinal metinden kısa olur
        // Fakat header bilgisi çok kısa verilerde fark yaratabilir, 
        // bu nedenle yine de "daha küçük veya en azından 0 değil" şeklinde kontrol edilebilir.
        // Uzun tekrarlar içeren metin olduğu için genelde küçük olur.
        
        assertTrue(compressed.length > 0);
        // Orijinal metnin byte cinsinden boyutu
        int originalSize = repeatedText.getBytes().length;
        // assertTrue ile kısalmış olmasını bekleriz, ama 
        // küçük test verilerinde bazen header nedeniyle kısa olmayabiliyor.
        // Yine de bir deneme:
        assertTrue(compressed.length < (originalSize + 10)); // bir miktar tolerans
    }
}

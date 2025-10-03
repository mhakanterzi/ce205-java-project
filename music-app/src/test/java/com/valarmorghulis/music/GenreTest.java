package com.valarmorghulis.music;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class GenreTest {

    private Genre genre;

    @Before
    public void setUp() {
        // Başlangıçta bir Genre nesnesi oluşturuyoruz
        genre = new Genre("Rock");
    }

    @Test
    public void testConstructor() {
        // Constructor ile "Rock" atandığını doğruluyoruz
        assertEquals("Rock", genre.getGenreName());
    }

    @Test
    public void testGetSetGenreName() {
        // Setter'ı kullanarak tür ismini değiştiriyoruz
        genre.setGenreName("Pop");
        // Getter ile güncel değer kontrolü
        assertEquals("Pop", genre.getGenreName());
    }

    @Test
    public void testToString() {
        // toString() metodu genreName döndürmelidir
        assertEquals("Rock", genre.toString());
        
        // Değişiklik yaptıktan sonra tekrar kontrol edelim
        genre.setGenreName("Jazz");
        assertEquals("Jazz", genre.toString());
    }
}

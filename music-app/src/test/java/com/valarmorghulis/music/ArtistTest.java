package com.valarmorghulis.music;

import org.junit.Before;
import org.junit.Test;

import java.util.Set;

import static org.junit.Assert.*;

public class ArtistTest {

    private Artist artistA;
    private Artist artistB;
    private Artist artistC;

    @Before
    public void setUp() {
        artistA = new Artist("ArtistA");
        artistB = new Artist("ArtistB");
        artistC = new Artist("ArtistC");
    }

    @Test
    public void testConstructor() {
        // Constructor'da atanan değerlerin doğru olduğunu test ediyoruz
        assertEquals("ArtistA", artistA.getArtistName());
        // Collaborations set'inin boş ve null olmadığını doğruluyoruz
        assertNotNull(artistA.getCollaborations());
        assertTrue(artistA.getCollaborations().isEmpty());
    }

    @Test
    public void testGetSetArtistName() {
        artistA.setArtistName("NewName");
        assertEquals("NewName", artistA.getArtistName());
    }

    @Test
    public void testAddCollaboration() {
        // Başlangıçta boş olduğundan emin olalım
        assertTrue(artistA.getCollaborations().isEmpty());
        assertTrue(artistB.getCollaborations().isEmpty());

        // artistA, artistB ile işbirliği
        artistA.addCollaboration(artistB);
        assertTrue(artistA.getCollaborations().contains(artistB));
        assertTrue(artistB.getCollaborations().contains(artistA));

        // Tekrar aynı işbirliğini eklemeyi deneyelim (should be idempotent)
        artistA.addCollaboration(artistB);
        assertEquals(1, artistA.getCollaborations().size());
        assertEquals(1, artistB.getCollaborations().size());

        // Null veya kendisiyle işbirliği eklemeye çalışalım
        artistA.addCollaboration(null);
        artistA.addCollaboration(artistA);
        // Değişiklik olmamalı
        assertEquals(1, artistA.getCollaborations().size());
        assertEquals(1, artistB.getCollaborations().size());
    }

    @Test
    public void testRemoveCollaboration() {
        // Öncelikle işbirliği ekleyelim
        artistA.addCollaboration(artistB);
        artistA.addCollaboration(artistC);

        // artistB ve artistC, artistA ile işbirliğine sahip
        assertTrue(artistB.getCollaborations().contains(artistA));
        assertTrue(artistC.getCollaborations().contains(artistA));
        assertEquals(2, artistA.getCollaborations().size());

        // Bir işbirliğini kaldıralım
        artistA.removeCollaboration(artistB);
        assertFalse(artistA.getCollaborations().contains(artistB));
        assertFalse(artistB.getCollaborations().contains(artistA));
        // ArtistC hâlâ işbirliğinde
        assertTrue(artistC.getCollaborations().contains(artistA));
        assertEquals(1, artistA.getCollaborations().size());

        // Null veya zaten yoksa bir şey yapmamalı
        artistA.removeCollaboration(null);
        artistA.removeCollaboration(artistB); // B zaten yok
        assertEquals(1, artistA.getCollaborations().size());
    }

    @Test
    public void testGetCollaborations() {
        // artistA’ya artistB ve artistC’yi ekliyoruz
        artistA.addCollaboration(artistB);
        artistA.addCollaboration(artistC);

        Set<Artist> collaborations = artistA.getCollaborations();
        assertEquals(2, collaborations.size());
        assertTrue(collaborations.contains(artistB));
        assertTrue(collaborations.contains(artistC));
    }

    @Test
    public void testToString() {
        assertEquals("ArtistA", artistA.toString());
        artistA.setArtistName("NewArtistA");
        assertEquals("NewArtistA", artistA.toString());
    }

    @Test
    public void testEquals_SameObject() {
        assertTrue(artistA.equals(artistA));
    }

    @Test
    public void testEquals_Null() {
        assertFalse(artistA.equals(null));
    }

    @Test
    public void testEquals_DifferentClass() {
        assertFalse(artistA.equals("Some String"));
    }

    @Test
    public void testEquals_DifferentName() {
        // artistA = "ArtistA", artistB = "ArtistB" => false
        assertFalse(artistA.equals(artistB));
    }

    @Test
    public void testEquals_SameNameDifferentCase() {
        // Aynı isim farklı case ile eşit olmalı (equalsIgnoreCase)
        Artist artistA2 = new Artist("artista");
        assertTrue(artistA.equals(artistA2));
    }

    @Test
    public void testHashCode() {
        // Aynı isimli iki artist için hashCode eşit olmalı
        Artist artistA2 = new Artist("artistA");
        assertEquals(artistA.hashCode(), artistA2.hashCode());

        // Farklı isimli
        assertNotEquals(artistA.hashCode(), artistB.hashCode());
    }
}

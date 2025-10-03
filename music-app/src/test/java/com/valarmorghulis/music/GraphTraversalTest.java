package com.valarmorghulis.music;

import org.junit.Before;
import org.junit.Test;

import java.util.*;

import static org.junit.Assert.*;

public class GraphTraversalTest {

    private ArtistManager artistManager;
    private GraphTraversal graphTraversal;

    @Before
    public void setUp() {
        // 1) Bellek içi (in-memory) ArtistManager oluşturuyoruz.
        //    Dosya erişimini kapatmak için loadArtists/saveArtists metotlarını override edip
        //    no-op (işlemsiz) hâle getiriyoruz. Bu şekilde testlerimiz 
        //    dosyaya dokunmadan bellek içinde çalışacak.
        artistManager = new ArtistManager() {
            @Override
            protected HashTable<String, Artist> loadArtists() {
                // Boş bir tablo döndür
                return new HashTable<>(100);
            }
            @Override
            protected void saveArtists() {
                // Disk yazma yok, pas geç
            }
        };

        // 2) GraphTraversal nesnesi
        graphTraversal = new GraphTraversal(artistManager);

        // 3) Test verisi (örnek sanatçılar + işbirlikleri)
        //    A - B - C şeklinde zincir, D - E şeklinde başka zincir, F tek başına
        //    A ile C arasında da B üzerinden bir yol olacak, D ve E bambaşka bir bileşen
        //    F tek başına bağımsız bir bileşen.
        artistManager.addArtist("A");
        artistManager.addArtist("B");
        artistManager.addArtist("C");
        artistManager.addArtist("D");
        artistManager.addArtist("E");
        artistManager.addArtist("F");

        // İşbirlikleri ekle (A<->B, B<->C, D<->E)
        artistManager.addCollaboration("A", "B");
        artistManager.addCollaboration("B", "C");
        artistManager.addCollaboration("D", "E");
        // F hiçbir işbirliğine dahil değil
    }

    /**
     * 1) BFS - Geçerli bir yol var (A -> B -> C).
     */
    @Test
    public void testBFS_FoundPath() {
        // BFS ile A'dan C'ye en kısa yol: [A, B, C]
        List<Artist> path = graphTraversal.bfs("A", "C");
        assertEquals(3, path.size());
        assertEquals("A", path.get(0).getArtistName());
        assertEquals("B", path.get(1).getArtistName());
        assertEquals("C", path.get(2).getArtistName());
    }

    /**
     * 2) BFS - Başlangıç veya hedef sanatçı yok.
     */
    @Test
    public void testBFS_ArtistNotExist() {
        // Başlangıç "X" yok
        List<Artist> path = graphTraversal.bfs("X", "B");
        assertTrue(path.isEmpty());

        // Hedef "Y" yok
        path = graphTraversal.bfs("A", "Y");
        assertTrue(path.isEmpty());
    }

    /**
     * 3) BFS - Hiç yol yok (A'dan D'ye)
     */
    @Test
    public void testBFS_NoPath() {
        // A - B - C connected, D - E connected, F tek başına
        // A'dan D'ye ulaşmak mümkün değil
        List<Artist> path = graphTraversal.bfs("A", "D");
        assertTrue(path.isEmpty());
    }

    /**
     * 4) DFS - Geçerli bir yol var (A -> B -> C)
     *    Farkı: BFS en kısa yol, DFS ise derinlik öncelikli bir yol döndürür.
     *    Ama bu örnekte de (A -> B -> C) dizisi gelebilir, 
     *    zira A -> B -> C dışında ekstra kollu bir yapı yok.
     */
    @Test
    public void testDFS_FoundPath() {
        List<Artist> path = graphTraversal.dfs("A", "C");
        assertFalse(path.isEmpty());
        assertEquals("A", path.get(0).getArtistName());
        // B muhtemelen 2. index, C 3. index
        assertEquals("C", path.get(path.size() - 1).getArtistName());
    }

    /**
     * 5) DFS - Başlangıç veya hedef sanatçı yok.
     */
    @Test
    public void testDFS_ArtistNotExist() {
        // Başlangıç "X" yok
        List<Artist> path = graphTraversal.dfs("X", "B");
        assertTrue(path.isEmpty());

        // Hedef "Y" yok
        path = graphTraversal.dfs("A", "Y");
        assertTrue(path.isEmpty());
    }

    /**
     * 6) DFS - Hiç yol yok (A'dan D'ye).
     */
    @Test
    public void testDFS_NoPath() {
        List<Artist> path = graphTraversal.dfs("A", "D");
        assertTrue(path.isEmpty());
    }

    /**
     * 7) BFS Traversal - Bir başlangıçtan (örneğin A) tüm bağlantıları BFS sırayla gezme
     */
    @Test
    public void testBFS_Traversal() {
        // A'dan BFS ile (A, B, C) sırayla listede olmalı.
        List<Artist> traversal = graphTraversal.bfsTraversal("A");
        assertEquals(3, traversal.size());
        // Beklenen sıra: A -> B -> C (BFS)
        assertEquals("A", traversal.get(0).getArtistName());
        assertEquals("B", traversal.get(1).getArtistName());
        assertEquals("C", traversal.get(2).getArtistName());
    }

    /**
     * 8) BFS Traversal - Başlangıç yok
     */
    @Test
    public void testBFS_Traversal_NotExist() {
        List<Artist> traversal = graphTraversal.bfsTraversal("X");
        assertTrue(traversal.isEmpty());
    }

    /**
     * 9) DFS Traversal - Bir başlangıçtan (örneğin A) tüm bağlantıları DFS sırayla gezme
     */
    @Test
    public void testDFS_Traversal() {
        // A'dan DFS, potansiyel sıra: A -> B -> C 
        // (stack-based, B eklenince B->C eklenir, vs.)
        List<Artist> traversal = graphTraversal.dfsTraversal("A");
        assertEquals(3, traversal.size());
        assertEquals("A", traversal.get(0).getArtistName());
        // B 2. sırada, C 3. sırada
        // BFS / DFS farkı gözetmeksizin 3 sanatçı
    }

    /**
     * 10) DFS Traversal - Başlangıç yok
     */
    @Test
    public void testDFS_Traversal_NotExist() {
        List<Artist> traversal = graphTraversal.dfsTraversal("Z");
        assertTrue(traversal.isEmpty());
    }

    /**
     * 11) Connected Components 
     *     A-B-C bir bileşen, D-E ayrı bir bileşen, F tek başına ayrı bir bileşen.
     *     Yani 3 bileşen bekliyoruz:
     *       1) {A, B, C}
     *       2) {D, E}
     *       3) {F}
     */
    @Test
    public void testFindConnectedComponents() {
        List<Set<Artist>> components = graphTraversal.findConnectedComponents();
        assertEquals(3, components.size());

        // Set'lerin boyutlarını kontrol: (3), (2), (1)
        // Sıradan bağımsız, bu yüzden hangi setin nerede olduğunu bulmak için 
        // her bir setin size'ını kontrol edebilir, 
        // veya A'nın hangi sette olduğunu bulup {A,B,C} olduğunu doğrulayabiliriz.

        // Bir yöntem: set boyutlarına bakarak 3 bileşenin (3,2,1) boyutları olduğunu doğrulayalım
        List<Integer> sizes = new ArrayList<>();
        for (Set<Artist> comp : components) {
            sizes.add(comp.size());
        }
        assertTrue(sizes.contains(3));
        assertTrue(sizes.contains(2));
        assertTrue(sizes.contains(1));

        // Daha ayrıntılı doğrulama için:
        // A'yı içeren bileşende B ve C de var mı?
        // D'yi içeren bileşende E var mı?
        // F'yi içeren bileşen tek midir?

        // A'yı içeren set
        Set<Artist> compA = components.stream()
                .filter(s -> s.stream().anyMatch(a -> a.getArtistName().equals("A")))
                .findFirst().orElse(Collections.emptySet());
        assertEquals(3, compA.size());
        assertTrue(compA.stream().anyMatch(a -> a.getArtistName().equals("B")));
        assertTrue(compA.stream().anyMatch(a -> a.getArtistName().equals("C")));

        // D'yi içeren set
        Set<Artist> compD = components.stream()
                .filter(s -> s.stream().anyMatch(a -> a.getArtistName().equals("D")))
                .findFirst().orElse(Collections.emptySet());
        assertEquals(2, compD.size());
        assertTrue(compD.stream().anyMatch(a -> a.getArtistName().equals("E")));

        // F'yi içeren set
        Set<Artist> compF = components.stream()
                .filter(s -> s.stream().anyMatch(a -> a.getArtistName().equals("F")))
                .findFirst().orElse(Collections.emptySet());
        assertEquals(1, compF.size());
    }
}

package com.valarmorghulis.music;
import org.junit.*;
import static org.junit.Assert.*;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class ConnectedComponentsMenuTest {

    private ArtistManager artistManager;
    private ConnectedComponentsMenu connectedComponentsMenu;
    private static final String ARTIST_FILE = "Artists.bin";

    @Before
    public void setUp() {
        // 1) Her test öncesi Artists.bin dosyasını silerek temiz başlıyoruz.
        File f = new File(ARTIST_FILE);
        if (f.exists()) {
            f.delete();
        }

        // 2) ArtistManager oluştur.
        //    Burada disk erişimini engellemek istiyorsanız,
        //    loadArtists() / saveArtists() metodlarını override edebilir veya mock yapabilirsiniz.
        artistManager = new ArtistManager();

        // 3) Bazı sanatçılar ekleyip işbirliklerini belirleyelim:
        //    A-B-C / D-E / F (tek başına)
        artistManager.addArtist("A");
        artistManager.addArtist("B");
        artistManager.addArtist("C");
        artistManager.addArtist("D");
        artistManager.addArtist("E");
        artistManager.addArtist("F");

        // İşbirlikleri
        artistManager.addCollaboration("A", "B");
        artistManager.addCollaboration("B", "C");
        artistManager.addCollaboration("D", "E");
        // F bağımsız

        // 4) Test edeceğimiz GUI: ConnectedComponentsMenu
        connectedComponentsMenu = new ConnectedComponentsMenu(artistManager);
        // İsterseniz görünmesin diyorsanız:
        // connectedComponentsMenu.setVisible(false);
    }

    @After
    public void tearDown() {
        // 1) Pencereyi kapat
        connectedComponentsMenu.dispose();

        // 2) Dosyayı temizle
        File f = new File(ARTIST_FILE);
        if (f.exists()) {
            f.delete();
        }
    }

    /**
     * 1) Constructor içinde temel bileşenler oluşturuluyor mu?
     *    - BorderLayout?
     *    - Merkezde JScrollPane, aşağıda buton paneli gibi...
     */
    @Test
    public void testConstructor_UIComponents() {
        // Layout: BorderLayout bekliyoruz
        assertTrue(connectedComponentsMenu.getLayout() instanceof BorderLayout);

        // İçerikte 3 ana bileşen: JScrollPane (TextArea) ve JPanel (Refresh butonu)
        int componentCount = connectedComponentsMenu.getContentPane().getComponentCount();
        assertEquals(3, componentCount);
    }

    /**
     * 2) loadConnectedComponents() -> 3 bileşen olması beklenir
     *    1) {A, B, C}
     *    2) {D, E}
     *    3) {F}
     */
    @Test
    public void testLoadConnectedComponents_Multiple() {
        // Menu açıldığında constructor, loadConnectedComponents()’i çağırdı.
        // Orada resultArea'ya A, B, C, D, E, F + "Component" yazıları eklenmiş olmalı.

        JTextArea textArea = getResultTextArea();
        String content = textArea.getText();

        // İçerik boş olmamalı
        assertNotNull(content);
        assertFalse(content.isEmpty());

        // 3 kez "Component " geçmeli (basit kontrol)
        int compCount = countOccurrences(content, "Component ");
        assertEquals(3, compCount);

        // Her sanatçı ismi var mı?
        assertTrue(content.contains("A"));
        assertTrue(content.contains("B"));
        assertTrue(content.contains("C"));
        assertTrue(content.contains("D"));
        assertTrue(content.contains("E"));
        assertTrue(content.contains("F"));
    }

    /**
     * 3) Refresh butonuna programatik olarak "doClick()" yaparak,
     *    tekrar loadConnectedComponents() çağrılmasını sağlıyoruz.
     *    - İçerikte yine aynı metin olmalı.
     */
    @Test
    public void testRefreshButton() {
        JButton refreshBtn = getRefreshButton();
        assertNotNull(refreshBtn);

        // Buton tıklama
        refreshBtn.doClick();

        // Tekrar text al
        JTextArea textArea = getResultTextArea();
        String content = textArea.getText();
        assertFalse(content.isEmpty());
    }

    /**
     * 4) Pencereyi kapatma
     */
    @Test
    public void testCloseWindow() {
        connectedComponentsMenu.dispose();
        assertFalse(connectedComponentsMenu.isVisible());
    }

    // ===== Yardımcı Metotlar =====

    /**
     * connectedComponentsMenu içindeki JTextArea'yı (resultArea) bulma
     */
    private JTextArea getResultTextArea() {
        Component[] comps = connectedComponentsMenu.getContentPane().getComponents();
        for (Component c : comps) {
            if (c instanceof JScrollPane) {
                JScrollPane scrollPane = (JScrollPane) c;
                // ScrollPane içindeki 'view' umarız JTextArea
                Component view = scrollPane.getViewport().getView();
                if (view instanceof JTextArea) {
                    return (JTextArea) view;
                }
            }
        }
        return null; // Bulunamazsa null döner
    }

    /**
     * "Refresh" butonunu (refreshButton) bulma
     */
    private JButton getRefreshButton() {
        Component[] comps = connectedComponentsMenu.getContentPane().getComponents();
        for (Component c : comps) {
            if (c instanceof JPanel) {
                JPanel panel = (JPanel) c;
                for (Component inner : panel.getComponents()) {
                    if (inner instanceof JButton) {
                        return (JButton) inner;
                    }
                }
            }
        }
        return null; // Bulunamazsa
    }

    /**
     * Bir metin içinde belirli bir alt dize (sub) kaç kere geçiyor?
     */
    private int countOccurrences(String text, String sub) {
        int count = 0;
        int idx = 0;
        while ((idx = text.indexOf(sub, idx)) != -1) {
            count++;
            idx += sub.length();
        }
        return count;
    }
}

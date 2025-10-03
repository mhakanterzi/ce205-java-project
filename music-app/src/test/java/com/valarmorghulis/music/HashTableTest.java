package com.valarmorghulis.music;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

import java.util.List;

public class HashTableTest {

    private HashTable<String, Integer> hashTable;

    @Before
    public void setUp() {
        hashTable = new HashTable<>(4); // başlangıç boyutu 4
    }

    @Test
    public void testConstructor() {
        // Başlangıçta tablo oluşturulmuş olmalı (içeride 4 LinkedList var)
        assertNotNull(hashTable);
        // keys() ve values() boş dönmeli
        assertTrue(hashTable.keys().isEmpty());
        assertTrue(hashTable.values().isEmpty());
    }

    @Test
    public void testPutAndGet() {
        hashTable.put("key1", 10);
        hashTable.put("key2", 20);

        // Mevcut anahtarları doğrulama
        assertEquals(Integer.valueOf(10), hashTable.get("key1"));
        assertEquals(Integer.valueOf(20), hashTable.get("key2"));

        // Var olmayan anahtar
        assertNull(hashTable.get("key3"));
    }

    @Test
    public void testUpdateExistingKey() {
        hashTable.put("key1", 10);
        hashTable.put("key1", 99); // Mevcut anahtarın değeri güncellenecek

        assertEquals(Integer.valueOf(99), hashTable.get("key1"));
    }

    @Test
    public void testRemoveExistingKey() {
        hashTable.put("key1", 10);
        hashTable.put("key2", 20);
        hashTable.put("key3", 30);

        // Silme işlemi başarılı olmalı (true) ve get() null döndürmeli
        assertTrue(hashTable.remove("key2"));
        assertNull(hashTable.get("key2"));

        // Diğer anahtarlar hâlâ erişilebilir olmalı
        assertEquals(Integer.valueOf(10), hashTable.get("key1"));
        assertEquals(Integer.valueOf(30), hashTable.get("key3"));
    }

    @Test
    public void testRemoveNonExistingKey() {
        hashTable.put("key1", 10);
        // Olmayan bir anahtar silinmeye çalışıldığında false dönmeli
        assertFalse(hashTable.remove("key2"));
    }

    @Test
    public void testKeysAndValues() {
        hashTable.put("key1", 10);
        hashTable.put("key2", 20);
        hashTable.put("key3", 30);

        List<String> keys = hashTable.keys();
        List<Integer> values = hashTable.values();

        assertEquals(3, keys.size());
        assertTrue(keys.contains("key1"));
        assertTrue(keys.contains("key2"));
        assertTrue(keys.contains("key3"));

        assertEquals(3, values.size());
        assertTrue(values.contains(10));
        assertTrue(values.contains(20));
        assertTrue(values.contains(30));
    }

    @Test
    public void testResizeTriggered() {
        // Başlangıç boyutu 4, LOAD_FACTOR_THRESHOLD = 0.75
        // 4 * 0.75 = 3 öğe ekleyince 3/4 = 0.75 => resize tetiklenecek
        hashTable.put("key1", 10);
        hashTable.put("key2", 20);
        hashTable.put("key3", 30); // Bu eklemeden sonra resize devreye girmeli

        // Kontrol için bir anahtar daha ekliyoruz
        hashTable.put("key4", 40);

        // Hâlâ tüm anahtarlara ulaşılabildiğini kontrol edelim
        assertEquals(Integer.valueOf(10), hashTable.get("key1"));
        assertEquals(Integer.valueOf(20), hashTable.get("key2"));
        assertEquals(Integer.valueOf(30), hashTable.get("key3"));
        assertEquals(Integer.valueOf(40), hashTable.get("key4"));
    }
}

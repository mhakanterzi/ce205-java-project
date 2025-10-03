package com.valarmorghulis.music;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;

/**
 * @class HashTable
 * @brief A generic hash table implementation with chaining for collision handling.
 *
 * @details This hash table provides basic operations such as put, get, and remove,
 * as well as methods to retrieve all keys and values. It automatically resizes
 * when the load factor exceeds a certain threshold.
 *
 * @tparam K The type of keys maintained by this hash table.
 * @tparam V The type of mapped values.
 */
public class HashTable<K, V> implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * @brief The size of the hash table (number of chains).
     */
    private int size;

    /**
     * @brief The total number of elements in the hash table.
     */
    private int count;

    /**
     * @brief The list of chains, where each chain is a linked list of entries.
     */
    private List<LinkedList<Entry<K, V>>> table;

    /**
     * @brief The load factor threshold for resizing the table.
     */
    private static final double LOAD_FACTOR_THRESHOLD = 0.75;

    /**
     * @class Entry
     * @brief Represents a key-value pair in the hash table.
     */
    private static class Entry<K, V> implements Serializable {
        private static final long serialVersionUID = 1L;

        /**
         * @brief The key of the entry.
         */
        K key;

        /**
         * @brief The value of the entry.
         */
        V value;

        /**
         * @brief Constructor for the Entry class.
         * 
         * @param key The key of the entry.
         * @param value The value of the entry.
         */
        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    /**
     * @brief Constructor for the HashTable class.
     * 
     * @param initialSize The initial size of the hash table.
     */
    public HashTable(int initialSize) {
        this.size = initialSize;
        this.count = 0;
        table = new LinkedList<>();
        for (int i = 0; i < size; i++) {
            table.add(new LinkedList<>());
        }
    }

    /**
     * @brief Hash function to compute the index for a given key.
     * 
     * @param key The key to hash.
     * @return The index corresponding to the key.
     */
    private int hash(K key) {
        return Math.abs(key.hashCode()) % size;
    }

    /**
     * @brief Inserts or updates a key-value pair in the hash table.
     * 
     * @param key The key to insert or update.
     * @param value The value associated with the key.
     */
    public void put(K key, V value) {
        if ((double) count / size >= LOAD_FACTOR_THRESHOLD) {
            resize();
        }

        int index = hash(key);
        LinkedList<Entry<K, V>> chain = table.get(index);
        for (Entry<K, V> entry : chain) {
            if (entry.key.equals(key)) {
                entry.value = value; // Update value if key exists
                return;
            }
        }
        chain.add(new Entry<>(key, value)); // Add new entry
        count++;
    }

    /**
     * @brief Retrieves the value associated with a given key.
     * 
     * @param key The key to search for.
     * @return The value associated with the key, or null if the key is not found.
     */
    public V get(K key) {
        int index = hash(key);
        LinkedList<Entry<K, V>> chain = table.get(index);
        for (Entry<K, V> entry : chain) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        return null; // Key not found
    }

    /**
     * @brief Removes a key-value pair from the hash table.
     * 
     * @param key The key to remove.
     * @return True if the key was successfully removed, false otherwise.
     */
    public boolean remove(K key) {
        int index = hash(key);
        LinkedList<Entry<K, V>> chain = table.get(index);
        for (Entry<K, V> entry : chain) {
            if (entry.key.equals(key)) {
                chain.remove(entry);
                count--;
                return true;
            }
        }
        return false; // Key not found
    }

    /**
     * @brief Resizes the hash table by doubling its size and rehashing all elements.
     */
    private void resize() {
        int newSize = size * 2;
        List<LinkedList<Entry<K, V>>> newTable = new LinkedList<>();
        for (int i = 0; i < newSize; i++) {
            newTable.add(new LinkedList<>());
        }

        // Rehash all existing elements into the new table
        for (LinkedList<Entry<K, V>> chain : table) {
            for (Entry<K, V> entry : chain) {
                int index = Math.abs(entry.key.hashCode()) % newSize;
                newTable.get(index).add(new Entry<>(entry.key, entry.value));
            }
        }

        // Replace the old table with the new one
        table = newTable;
        size = newSize;
    }

    /**
     * @brief Retrieves all keys in the hash table.
     * 
     * @return A list of all keys.
     */
    public List<K> keys() {
        List<K> keys = new LinkedList<>();
        for (LinkedList<Entry<K, V>> chain : table) {
            for (Entry<K, V> entry : chain) {
                keys.add(entry.key);
            }
        }
        return keys;
    }

    /**
     * @brief Retrieves all values in the hash table.
     * 
     * @return A list of all values.
     */
    public List<V> values() {
        List<V> values = new LinkedList<>();
        for (LinkedList<Entry<K, V>> chain : table) {
            for (Entry<K, V> entry : chain) {
                values.add(entry.value);
            }
        }
        return values;
    }
}

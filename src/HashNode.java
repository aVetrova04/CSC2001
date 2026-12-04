// Name: Arina Vetrova

/*
 * Data Definition:
 * A HashNode<K, V> is a key-value pair in a linked list.
 * It has a key, value, and the rest of the list
 *
 * Examples:
 * new HashNode<>(1, "A", null)
 * new HashNode<>(2, "B", new HashNode<>(1, "A", null))
 */

public record HashNode<K, V>(K key, V value, HashNode<K, V> rest) {
}
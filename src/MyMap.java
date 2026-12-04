// Name: Arina Vetrova

/*
 * Design Recipe:
 * Purpose:
 * Defines the methods required for a HashMap.
 *
 * Examples:
 * getItem(1) returns the value associated with key 1.
 * contains(1) returns true if key 1 exists.
 */
public interface MyMap<K, V> {
  V getItem(K key);

  void setItem(K key, V value);

  V removeItem(K key);

  boolean contains(K key);

  int size();

  HashNode<K, V> entries();
}
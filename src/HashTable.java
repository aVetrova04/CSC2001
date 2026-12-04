// Name: Arina Vetrova

/*
 * Design Recipe:
 * Purpose:
 * Implements a hashtable using chaining.
 * At each index of the table there is a linked list of HashNodes.
 *
 * Examples:
 * HashTable<Integer, String> map = HashTable.emptyTable();
 * map.setItem(1, "Apple");
 * map.getItem(1) returns "Apple".
 */
public class HashTable<K, V> implements MyMap<K, V> {

  private HashNode<K, V>[] table;
  private int size;

  public HashTable(HashNode<K, V>[] table, int size) {
    this.table = table;
    this.size = size;
  }

  public static <K, V> HashTable<K, V> emptyTable() {
    HashNode<K, V>[] table = new HashNode[10];
    return new HashTable<>(table, 0);
  }

  private int hash(K key) {
    return Math.floorMod(key.hashCode(), table.length);
  }

  public V getItem(K key) {
    int index = hash(key);
    HashNode<K, V> current = table[index];

    while (current != null) {
      if (current.key().equals(key)) {
        return current.value();
      }
      current = current.rest();
    }

    throw new IllegalArgumentException("Key not found");
  }

  public void setItem(K key, V value) {
    int index = hash(key);
    HashNode<K, V> current = table[index];

    while (current != null) {
      if (current.key().equals(key)) {
        table[index] = replaceValue(table[index], key, value);
        return;
      }
      current = current.rest();
    }

    if (size + 1 > table.length) {
      resize();
      index = hash(key);
    }

    table[index] = new HashNode<>(key, value, table[index]);
    size++;
  }

  private HashNode<K, V> replaceValue(
          HashNode<K, V> node, K key, V value) {

    if (node == null) {
      return null;
    }

    if (node.key().equals(key)) {
      return new HashNode<>(key, value, node.rest());
    }

    return new HashNode<>(
            node.key(),
            node.value(),
            replaceValue(node.rest(), key, value));
  }

  private void resize() {
    HashNode<K, V>[] oldTable = table;

    @SuppressWarnings("unchecked")
    HashNode<K, V>[] newTable = new HashNode[oldTable.length * 2];

    table = newTable;
    size = 0;

    for (HashNode<K, V> chain : oldTable) {
      HashNode<K, V> current = chain;

      while (current != null) {
        setItem(current.key(), current.value());
        current = current.rest();
      }
    }
  }

  public V removeItem(K key) {
    int index = hash(key);
    HashNode<K, V> current = table[index];
    HashNode<K, V> previous = null;

    while (current != null) {
      if (current.key().equals(key)) {
        if (previous == null) {
          table[index] = current.rest();
        } else {
          table[index] = removeNode(table[index], key);
        }

        size--;
        return current.value();
      }

      previous = current;
      current = current.rest();
    }

    throw new IllegalArgumentException("Key not found");
  }

  private HashNode<K, V> removeNode(HashNode<K, V> node, K key) {
    if (node == null) {
      return null;
    }

    if (node.key().equals(key)) {
      return node.rest();
    }

    return new HashNode<>(
            node.key(),
            node.value(),
            removeNode(node.rest(), key));
  }

  public boolean contains(K key) {
    int index = hash(key);
    HashNode<K, V> current = table[index];

    while (current != null) {
      if (current.key().equals(key)) {
        return true;
      }
      current = current.rest();
    }

    return false;
  }

  public int size() {
    return size;
  }

  public HashNode<K, V> entries() {
    HashNode<K, V> result = null;

    for (HashNode<K, V> chain : table) {
      HashNode<K, V> current = chain;

      while (current != null) {
        result = new HashNode<>(
                current.key(),
                current.value(),
                result);
        current = current.rest();
      }
    }

    return result;
  }
}
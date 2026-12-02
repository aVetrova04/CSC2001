/*     TODO
Name:
Design Recipe of interface

*/
public interface MyMap<K, V> {
  public V getItem(K key);

  public void setItem(K key, V value);

  public V removeItem(K key);

  public boolean contains(K key);

  public int size();

  public HashNode<K, V> entries();
}

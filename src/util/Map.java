package util;

import java.util.Collection;
import java.util.function.BiConsumer;

public interface Map<K, V> {
	public V get(K key);
	public V getOrDefault(K key, V defaultValue);
	public V put(K key, V value);
	public V remove(K key);
//	public V replace(K key, V newValue);
	public boolean isEmpty();
	public HashSet<K> keySet();
	public void clear();
	public boolean containsKey(K key);
	public boolean containsValue(V value);
	public HashSet<HashMap.Entry<K, V>> entrySet();
	public void forEach(BiConsumer<K, V> action);
	public int size();
	public Collection<V> values();
}

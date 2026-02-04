package util;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.BiConsumer;

public class HashMap<K, V> implements Map<K, V>, Iterable<util.HashMap.Entry<K, V>> {
	public int capacity = 16;
	private Entry<K, V>[] table;
	private int size;

	public Entry<K, V>[] getTable() {
		return table;
	}

	public static class Entry<K, V> {
		public K key;
		public V value;
		Entry<K, V> next;

		Entry(K key, V value) {
			this.key = key;
			this.value = value;
			this.next = null;
		}

		@Override
		public boolean equals(Object entryObject) {
			if (this == entryObject)
				return true;
			if (!(entryObject instanceof Entry))
				return false;
			Entry<?, ?> castedEntryObject = (Entry<?, ?>) entryObject;
			return this.key.equals(castedEntryObject.key);
		}

		@Override
		public int hashCode() {
			return key.hashCode();
		}
	}

	public HashMap() {
		table = new Entry[capacity];
		this.size = 0;
	}

	private int getIndex(K key) {
		return Math.abs(key.hashCode()) % capacity;
	}

	public V put(K key, V value) {

		// Getting index of the bucket
		int index = getIndex(key);
		Entry<K, V> head = table[index];

		// When the bucket is empty we directly put the entry
		if (head == null) {
			table[index] = new Entry<>(key, value);
			size++;
			return value;
		}

		Entry<K, V> current = head;

		// When the key matches with an existing key then we update it
		while (current != null) {
			if (current.key.equals(key)) {
				current.value = value;
				return value;
			}
			current = current.next;
		}

		// When all the above conditions get false we put it inside the bucket
		Entry<K, V> newNode = new Entry<>(key, value);
		newNode.next = head;
		table[index] = newNode;
		size++;
		return value;
	}

	public V get(K key) {

		// Getting index of the bucket
		int index = getIndex(key);
		Entry<K, V> current = table[index];

		// Looping through each item in the bucket and get the value for the key
		while (current != null) {
			if (current.key.equals(key)) {
				return current.value;
			}
			current = current.next;
		}

		return null;
	}

	public V remove(K key) {

		// Getting index of the bucket
		int index = getIndex(key);
		Entry<K, V> current = table[index];
		Entry<K, V> prev = null;

		while (current != null) {
			if (current.key.equals(key)) {
				if (prev == null) {
					// Here null specifies if the first element matches the key
					table[index] = current.next;
				} else {
					// The key matches but the matched element has the previous element so In order
					// to remove an element we make the next element of the previous element as the
					// next element of the current element by skipping current element
					prev.next = current.next;
				}
				size--;
				return current.value;
			}
			// update condition of the loop
			prev = current;
			current = current.next;
		}

		return null;
	}

	public int size() {
		return this.size;
	}

	@Override
	public V getOrDefault(K key, V defaultValue) {
		V value = get(key);
		if (value == null) {
			return defaultValue;
		}
		return value;
	}

	@Override
	public boolean isEmpty() {
		return this.size == 0;
	}

	@Override
	public void clear() {
		this.table = new Entry[capacity];
	}

	@Override
	public boolean containsKey(K key) {
		int index = getIndex(key);
		Entry current = table[index];
		while (current != null) {
			if (current.key.equals(key)) {
				return true;
			}
			current = current.next;
		}
		return false;
	}

	@Override
	public boolean containsValue(V value) {
		for (Entry current : table) {
			while (current != null) {
				if (current.value.equals(value)) {
					return true;
				}
				current = current.next;
			}
		}
		return false;
	}

	@Override
	public HashSet<K> keySet() {
		HashSet<K> set = new HashSet<>();
		for (Entry<K, V> currentNode : table) {
			while (currentNode != null) {
				set.add(currentNode.key);
				currentNode = currentNode.next;
			}
		}
		return set;
	}

	@Override
	public HashSet<Entry<K, V>> entrySet() {
		HashSet<Entry<K, V>> set = new HashSet<>();
		for (Entry<K, V> currentNode : table) {
			while (currentNode != null) {
				set.add(currentNode);
				currentNode = currentNode.next;
			}
		}
		return set;
	}

	@Override
	public void forEach(BiConsumer<K, V> action) {
		for (int i = 0; i < capacity; i++) {
			Entry<K, V> current = table[i];
			while (current != null) {
				action.accept(current.key, current.value);
				current = current.next;
			}
		}
	}

	@Override
	public Collection<V> values() {
		return new Values();
	}

	@Override
	public Iterator<Entry<K, V>> iterator() {
		// TODO Auto-generated method stub
		return new HashMapIterator();
	}

	private class HashMapIterator implements Iterator<Entry<K, V>> {

		private int bucketIndex = 0;
		private Entry<K, V> current = null;

		@Override
		public boolean hasNext() {
			while (current == null && bucketIndex < capacity) {
				current = table[bucketIndex++];
			}
			return current != null;
		}

		@Override
		public Entry<K, V> next() {
			if (!hasNext()) {
				throw new NoSuchElementException();
			}

			Entry<K, V> result = current;
			current = current.next;
			return result;
		}

	}

	class Values implements Collection<V> {

		@Override
		public Iterator<V> iterator() {
			return new ValueIterator();
		}

		@Override
		public int size() {
			return HashMap.this.size();
		}

		@Override
		public boolean contains(Object value) {
			return HashMap.this.containsValue((V) value);
		}

		@Override
		public boolean add(V arg0) {
			return false;
		}

		@Override
		public boolean addAll(Collection<? extends V> c) {
			// TODO Auto-generated method stub
			return false;
		}

		@Override
		public void clear() {
			// TODO Auto-generated method stub

		}

		@Override
		public boolean containsAll(Collection<?> c) {
			// TODO Auto-generated method stub
			return false;
		}

		@Override
		public boolean isEmpty() {
			// TODO Auto-generated method stub
			return false;
		}

		@Override
		public boolean remove(Object o) {
			// TODO Auto-generated method stub
			return false;
		}

		@Override
		public boolean removeAll(Collection<?> c) {
			// TODO Auto-generated method stub
			return false;
		}

		@Override
		public boolean retainAll(Collection<?> c) {
			// TODO Auto-generated method stub
			return false;
		}

		@Override
		public Object[] toArray() {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public <T> T[] toArray(T[] arg0) {
			// TODO Auto-generated method stub
			return null;
		}
	}

	private class ValueIterator implements Iterator<V> {
		private int bucketIndex = 0;
		private Entry<K, V> current = null;

		@Override
		public boolean hasNext() {
			while (current == null && bucketIndex < capacity) {
				current = table[bucketIndex++];
			}
			return current != null;
		}

		@Override
		public V next() {
			if (!hasNext()) {
				throw new NoSuchElementException();
			}

			V value = current.value;
			current = current.next;
			return value;
		}
	}

}

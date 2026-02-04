package util;

import java.util.Iterator;

import java.util.NoSuchElementException;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import util.HashMap.Entry;

public class HashSet<T> implements Set<T>, Iterable<T> {
	private static final Object Present = new Object();
	private HashMap<T, Object> map;
	
	public HashSet() {
		this.map = new HashMap<>();
	}
	
	@Override
	public boolean add(T object) {
		if(map.get(object) != null) return false;
		map.put(object, Present);
		return true;
	}
	
	@Override
	public int size() {
		return map.size();
	}

	@Override
	public boolean remove(T object) {
		if(map.get(object) == null) return false;
		map.remove(object);
		return true;
	}

	@Override
	public boolean contains(T object) {
		return map.get(object) != null;
	}

	@Override
	public  void forEach(Consumer<? super T> action) {
		HashSet<T> set = (HashSet<T>) map.keySet();
		for(T key: set) {
			action.accept(key);
		}
	}

	@Override
	public boolean isEmpty() {
		return !(map.size()>0);
	}

	@Override
	public T[] toArray() {
		Object[] array = new Object[map.size()];
		int i=0;
		
		for(T val: this) {
			array[i++] = val;
		}
		
		return (T[]) array;
	}

	@Override
	public Iterator<T> iterator() {
		// TODO Auto-generated method stub
		return new SetIterator();
	}
	
	private class SetIterator<T> implements Iterator<T> {

		private Iterator<Entry<T, Object>> entryIterator = (Iterator) map.iterator();
		
		@Override
		public boolean hasNext() {
			return entryIterator.hasNext();
		}

		@Override
		public T next() {
			return (T) entryIterator.next().value;
		}
		
	}
}

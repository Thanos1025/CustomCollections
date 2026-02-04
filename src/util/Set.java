package util;

import java.util.function.Consumer;

public interface Set<T> {
	public boolean add(T object);
	public boolean remove(T object);
	public int size();
	public boolean contains(T object);
	public boolean isEmpty();
	public Object[] toArray();
}

package util;

public interface VersionedStackInterface<T> {
    void push(T value);
    T pop();
    T peek();
    boolean isEmpty();
    int size();
    int snapshot();
    void rollback(int versionId);
	int size(int versionId);
	String display();
}

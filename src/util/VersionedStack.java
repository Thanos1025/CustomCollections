package util;

public class VersionedStack<T> implements VersionedStackInterface<T> {
	
	private HashMap<Integer, Node<T>> versionHeads;
	private HashMap<Integer, Integer> versionSizes;
	
	int currentVersion;
	int nextVersionId;
	
	public VersionedStack() {
		this.versionHeads = new HashMap<>();
		this.versionSizes = new HashMap<>();
		this.currentVersion = 0;
		this.nextVersionId = 1;
	}
	
	private class Node<T> {
		final T value;
		final Node next;
		public Node(T value, Node next) {
			this.value = value;
			this.next = next;
		}
	}
	
	@Override
	public void push(T value) {
		Node<T> oldHead = versionHeads.get(currentVersion);
		Node<T> newHead = new Node(value, oldHead);
		int newVersion = nextVersionId++;
		versionHeads.put(newVersion, newHead);
		if(versionSizes.size()!=0) {
			versionSizes.put(newVersion, versionSizes.get(currentVersion)+1);
		}else {
			versionSizes.put(newVersion, 1);
		}
		currentVersion = newVersion;
	}

	@Override
	public T pop() {
		Node<T> oldHead = versionHeads.get(currentVersion);
		
		int newVersion = nextVersionId++;
		versionHeads.put(newVersion, oldHead.next);
		versionSizes.put(newVersion, versionSizes.get(currentVersion)-1);
		currentVersion = newVersion;
		return oldHead.value;
	}

	@Override
	public T peek() {
		Node<T> currentHead = versionHeads.get(currentVersion);
		return currentHead.value;
	}

	@Override
	public boolean isEmpty() {
		return versionSizes.get(currentVersion) == 0;
	}

	@Override
	public int size() {
		return versionSizes.get(currentVersion);
	}
	
	@Override
	public int size(int versionId) {
		return versionSizes.get(versionId);
	}

	@Override
	public int snapshot() {
		return currentVersion;
	}

	@Override
	public void rollback(int versionId) {
		currentVersion = versionId;
	}
	
	@Override
	public String display() {
		StringBuilder result = new StringBuilder();
		Node currentNode = versionHeads.get(currentVersion);
		result.append("[");
		while(currentNode!=null) {
			if(currentNode.next != null) {
				result.append(currentNode.value);
				result.append(",");
			}else {
				result.append(currentNode.value);
			}
			currentNode = currentNode.next;
		}
		result.append("]");
		return result.toString();
	}

}

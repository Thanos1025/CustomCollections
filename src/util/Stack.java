package util;

public class Stack<T> {
	
	private static class Node<T>{
		T data;
		Node next;
		
		Node(T data){
			this.data = data;
			this.next = null;
		}
	}
	
	private Node top;
	
	public void push(T data) {
		Node newNode = new Node<T>(data);
		newNode.next = top;
		top = newNode;
	}
	
	public T pop() {
		if(top == null) {
			System.out.println("Stack is empty");
			return null;
		}
		T value = (T) top.data;
		top = top.next;
		return value;
	}
	
	public T peek() {
		if(top == null) {
			System.out.println("Stack is empty");
			return null;
		}
		return (T) top.data;
	}
	
	public boolean isEmpty() {
		return top == null;
	}
	
	public String display() {
		StringBuilder result = new StringBuilder();
		Node currentNode = top;
		result.append("[");
		while(currentNode!=null) {
			if(currentNode.next != null) {
				result.append(currentNode.data);
				result.append(",");
			}else {
				result.append(currentNode.data);
			}
			currentNode = currentNode.next;
		}
		result.append("]");
		return result.toString();
	}
}

package view;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

import util.HashMap;
import util.HashMap.Entry;
import util.Stack;
import util.VersionedStack;

public class Main {
	public static void main(String[] args) {
		
		VersionedStack<String> stack = new VersionedStack<>();
		
		stack.push("Arun");
		stack.push("Guna");
		stack.push("Balaji");
		
		System.out.println(stack.display());
		
//		System.out.println(stack.pop());
//		System.out.println(stack.pop());
		
//		stack.rollback(0);
		System.out.println(stack.snapshot());
		

		
		
//		Stack<Integer> dummy = new Stack();
//		dummy.push(12);
//		dummy.push(14);
//		dummy.push(354);
//		dummy.push(57);
//		System.out.println(dummy.display());
		
//		java.util.Stack<Integer> dummy2 = new java.util.Stack<>();
//		dummy2.push(13);
//		dummy2.push(1234);
//		dummy2.push(22);
////		dummy2.search(22);
//		System.out.println(dummy2.add(1234323));
//		System.out.println(dummy2.pop());
		
//		VersionedStack<Integer> dummy3 = new VersionedStack<>();
//		dummy3.push(13);
//		dummy3.push(54);
//		dummy3.push(88);
//		System.out.println(dummy3.snapshot());
//		System.out.println(dummy3.size());
//		dummy3.rollback(2);
//		System.out.println(dummy3.size()+dummy3.pop());
//		dummy3.rollback(3);
//		System.out.println(dummy3.peek()+" "+dummy3.size());
//		dummy3.rollback(4);
//		System.out.println(dummy3.peek()+" "+dummy3.size());
		
//		HashMap<Integer, String> dummy4 = new HashMap<>();
//		dummy4.put(1, "Anas");
//		dummy4.put(2, "Balaji");
//		dummy4.put(4, "Guna");
//		for(int key: dummy4.keySet()) {
//			System.out.println(key);
//		}
		
//		java.util.HashMap<Integer, String> dummy5 = new java.util.HashMap<>();
//		dummy5.put(1, "Yogi");
//		dummy5.put(4, "Guna");
//		System.out.println(dummy5.values());
//		System.out.println(dummy5.get(1));
		
//		java.util.HashSet<Integer> dummy6 = new HashSet<>();
//		System.out.println(dummy6.add(23432));
//		System.out.println(dummy6.remove(123));
	}
}

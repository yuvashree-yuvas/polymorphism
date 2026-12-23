package com.pack;
import java.util.ArrayList;


public class ArrayListDemo {

	public static void main(String[] args) {
		int a = 100;
		ArrayList<String> al = new ArrayList<String>();
		al.add("java");
		al.add("python");
		al.add("PHP");
		al.add("Ruby");
		al.add("Swift");
		System.out.println(al);

		al.add(1, "kotlin");
		System.out.println("After adding element at index 1: " + al);
		al.remove(3);
		System.out.println("Element removed from index 3 : " + al);
		System.out.println("Element Swift removed: " + al);
		System.out.println("List after updation of value:" + al);

	}

}

package com.pack;

public class Try_catch_Exception {

	public static void main(String[] args) {
		System.out.println("check before try block execution");
		try {
			int[]mynumbers= {41,32,83,54,75};
			System.out.println(mynumbers[5]);
		}
		catch(Exception e) {
			System.out.println(e);
		}
		finally {
			System.out.println("check am i executed");
		}
		System.out.println("no block execution");

	}

}

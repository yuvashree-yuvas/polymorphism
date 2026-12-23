package com.pack;

import java.util.Scanner;

public class ScannerPro {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
				System.out.println("Enter username");
		String username =s.nextLine();
		System.out.println("Enter password");
		String password =s.nextLine();
		System.out.println("Username is:" +username);
		System.out.println("Password is:"+password);
			
	}

}


package com.yuva;

public class InstanceVariable {
	int d;
	
	void add(int a,int b) {
		int d=10;
		System.out.println(a+b+d);
	}


	public static void main(String[] args) {
		InstanceVariable sum= new InstanceVariable();
		sum.add(20,15);

	}

}

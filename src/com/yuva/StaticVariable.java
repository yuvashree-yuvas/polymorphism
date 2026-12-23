package com.yuva;

public class StaticVariable {
	int x;
	static int y;
	void increment() {
		x++;
		y++;
		System.out.println("nonstatic:"+x+ "static:"+y);
	}

	public static void main(String[] args) {
		StaticVariable my=new StaticVariable();
		my.increment();
		my.increment();
		StaticVariable my1=new StaticVariable();
		my1.increment();
		my1.increment();
		StaticVariable my2 =new StaticVariable();
		my2.increment();
		my2.increment();

	}

}

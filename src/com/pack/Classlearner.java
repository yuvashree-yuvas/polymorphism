package com.pack;

public class Classlearner {
	int x=1;
	static  int y=1;
	void counter() {
		x++;
		y++;
		System.out.println("non static="+x+ "static="+y);
	}

	public static void main(String[] args) {
Classlearner c= new Classlearner();
c.counter();
	Classlearner d=new Classlearner();
	d.counter();
Classlearner e= new Classlearner();
e.counter();
}
}


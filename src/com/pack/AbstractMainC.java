package com.pack; 
abstract class Abase{
	int a=100,b=50,c; 
	void add() {
	c=a+b;
	System.out.println(c);
}
 abstract void sub();
 }

public class AbstractMainC extends Abase{
	void sub() {
		c=a-b;
		System.out.println(c);
	}
	public static void main(String[] args) {
		AbstractMainC abs=new
				AbstractMainC();
		abs.add();
		abs.sub();

	}

}

package com.pack;
 public class constructorclass{
constructorclass(){
	System.out.println("constructor method");
}
void display() {
	System.out.println("display method");
}
void display1() {
	System.out.println("display1 method");
}

	public static void main(String[] args) {
	constructorclass c= new constructorclass();
	c.display();
	c.display1();

	}

}

package com.pack;

public class MethodOverloading {
void display(int i) {
	System.out.println(i+i);
}
void display(char c) {
System.out.println(c);
}
void display(String y){
	System.out.println(y);
}
void display(int a, char b) {
	System.out.println(a);
	System.out.println(b);
	
}
void display(int n,String r) {
	System.out.println(r);
	
}
	public static void main(String[] args) {
		MethodOverloading m= new MethodOverloading();
		m.display(100);
		m.display(30,'y');
		m.display("YUVASHREE  THE BOSS");
		m.display(10,"ten");
		m.display(200);

	}

}

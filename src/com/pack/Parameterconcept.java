package com.pack;

public class Parameterconcept {
int a,b,c;

void dispaly(int x,int y) {
	a=x;
	b=y;
	c=a+b;
	System.out.println(c);
}
	public static void main(String[] args) {
		Parameterconcept p =new Parameterconcept();
		p.dispaly(80,60);

	}

}

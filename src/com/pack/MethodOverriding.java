package com.pack;

class mbase {
	int r = 20;

	void print() {
		r = r * r * r;
		System.out.println(r);

	}
}

public class MethodOverriding extends mbase {
	int p = 40;

	void print() {
		p = p * p * p;
		System.out.println(p);

	}

	public static void main(String[] args) {
		mbase mb = new mbase();
		mb.print();
		MethodOverriding y = new MethodOverriding();
		y.print();

	}

}

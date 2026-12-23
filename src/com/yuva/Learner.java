package com.yuva;


public class Learner {
	Learner(int x) {
		this.x=1000;
	}
			public Learner(int x,String s) {
				this.x=1000;
				this.name=s;
		
	}
	int x;
	String name;
	 

	void display() {
		System.out.println(x+"-->"+ name);
	}
	//public void display(int x,String name) {
		//System.out.println(x+"-->"+name);
	//}
	public static void main(String[] args) {
		Learner my=new Learner(1000);
		my.display();
		Learner my1=new Learner(100,"yuva");
		my1.display();
	}

}

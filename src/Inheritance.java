class base{
	void add() {
		int a, b=20,c=30;
		a=b+c;
		System.out.println(a);
	}
	void sub() {
		int a,b=20,c=30;
		a=b-c;
		System.out.println(a);
	}
}
public class Inheritance extends base {
void multi() {
	int a=10,b=30,c=30;
	int d= a*b*c;
	System.out.println(d);
}
void div() {
	int a=90,b=30,c;
	c=a/b;
	System.out.println(c);
}
	public static void main(String[] args) {
		Inheritance i =new Inheritance();
		i.add();
		i.sub();
		i.multi();
		i.div();

	}

}

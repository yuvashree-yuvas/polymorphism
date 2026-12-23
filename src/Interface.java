
interface one{
	void add();
}
interface two{
	void sub();
}

public class Interface implements one,two{
int a= 100,b=50,c;
public void add() {
	c=a+b;
	System.out.println(c);
	
}
public void sub() {
	c=a-b;
	System.out.println(c);
	
}
void multi() {
int a=10,b=20,c=30;
int d=a*b*c;
System.out.println(d);
}
void div() {
	int a=20,b=10;
	int d=a/b;
	System.out.println(d);
}

	public static void main(String[] args) {
	Interface i = new Interface();
	i.add();
	i.sub();
	i.multi();
	i.div();
	

	}

}

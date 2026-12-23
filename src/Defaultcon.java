
public class Defaultcon {
	int id = 100;
	String name = "Yuvashree";

Defaultcon(){
	int i=100;
	System.out.println(id+"C"+name);
}
	void display() {
		System.out.println(id+"D"+name);
	}


	public static void main(String[] args) {
		Defaultcon s1 = new Defaultcon();
		Defaultcon s2 = new Defaultcon();
		Defaultcon s3 = new Defaultcon();
		s1.display();
		s2.display();
		s3.display();

	}

}

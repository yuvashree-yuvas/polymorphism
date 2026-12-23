package com.pack;

public class IFElse {

	public static void main(String[]args) {
		int mark=45;
				if(mark>50) {
					System.out.println("pass mark");
				}else {
					System.out.println("fail mark");
				}

	int m=75;
	if (m>=90) {
		System.out.println("A Grade");
	}else if (m>=80) {
		System.out.println("B Grade");
	}else if (m>=60) {
		System.out.println("C Grade");
	}else {
		System.out.println("FAIL");
	}

int age=27;
int weight=63;
if(age>18) {
	if(weight>50) {
	System.out.println("Eligible to denote blood");
}else {
	System.out.println("not Eligible to denote blood");
}
}
else {

		System.out.println("age must be greater than 18");
	}
	int day = 3;
	switch(day) {
	case 1:
	System.out.println("It's monday");
	break;
	case 2:
		System.out.println("It's tuesday");
		break;
	case 3:
		System.out.println("It's wednesday");
		break;
	case 4:
		System.out.println("It's thursday");
		break;
	case 5:
		System.out.println("It's friday");
		break;
	case 6:
		System.out.println("It's saturday");
		break;
	case 7:
		System.out.println("It's sunday");
		break;
		default:
			System.out.println("invalid number");
			break;
	}
	}
}

		
	
	
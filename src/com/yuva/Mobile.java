package com.yuva;

public class Mobile {
	public void takeselfie() {
		System.out.println("photo captured");
	}
	public void uploadselfie() {
		System.out.println("selfie uploaded");
	}
	public void makecall(int mobilenumber){//parameter with argument
		System.out.println("mobile number:  "+mobilenumber);
	}
	public static void main(String[] args) {
	
	Mobile my =new Mobile();
	my.takeselfie(); 
	my.makecall(770852097);
	my.uploadselfie();
}

}

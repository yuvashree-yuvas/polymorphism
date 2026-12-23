package com.yuva;

import java.util.Arrays;

public class Array {


	public static void main(String[] args) {
		String[]Fruits= {"apple","orange","grapes","banana","rose"};//without declaring value
		System.out.println(Fruits[3]);
		System.out.println(Fruits.length-1);
		System.out.println(Fruits.length);
		System.out.println(Fruits[Fruits.length-2]);
		System.out.println(Arrays.toString(Fruits));
		System.out.println(Fruits[3]);
		
		int a[]=new int [5];//with declaring value
		
		a[0]=96;
		a[1]=93;
		a[2]=80;
		a[3]=99;
		a[4]=100;
		System.out.println(a[3]);
		System.out.println(Arrays.toString(a));
		System.out.println(a.length);
		System.out.println(a[a.length-1]);
		System.out.println(a[4]);
	}

}

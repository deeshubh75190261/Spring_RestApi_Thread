package com.springboot.rest.dao;

public class Immutable {

	public static void main(String[] args) {

		String str = "Knowledge";
		String s = str;
		str = str.concat(" Base");
		System.out.println(str);

		System.out.println("SSS" + s);

		String s1 = "Deepak";
		s1 = "patil";

		System.out.println(s1);

		int num = 10;
		System.out.println("num " + num);

		num = 25;
		System.out.println("new num is :" + num);

		Integer n = 20;
		System.out.println("Integer n " + n);

		n = 45;

		System.out.println("New n :" + n);
	}

}

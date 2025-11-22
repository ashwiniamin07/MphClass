package com.mph.Maven22Project;

public class CustomException {

	public static void main(String[] args) throws AgeNotSuffientException {
		Person p=new Person("swapna",123,15);
		System.out.println(p);
		
		p.checkEligibility();
		
		System.out.println("Application closed");

	}

}

package com.mph.Maven22Project;

import java.util.Scanner;

public class DemoException {

	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		System.out.println("enter a");
//		int a=sc.nextInt();
//		System.out.println("enter b");
//		int b=sc.nextInt();
		int a=5;
		int b[]= {2,3,4,0};
		String str=null;
		try{
			System.out.println(str.charAt(0));
		}catch(NullPointerException ne) {
			ne.printStackTrace();
		}
		//System.out.println("Application Completed");
		
		try {
			for(int i=0;i<=b.length;i++) {
				System.out.println(a/b[i]);
			}
		}catch(ArithmeticException ae) {
			ae.printStackTrace();
		}catch(ArrayIndexOutOfBoundsException ai) {
			ai.printStackTrace();
		}
		catch(RuntimeException rn) {
			rn.printStackTrace();
		}catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println("Application closed successfully");
		

	}

}

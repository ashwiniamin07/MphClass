package com.mph.Maven22Project;

public class MyCalculator{


	public static void main(String[] args) {
//		Calculator mc =(int a, int b)->  a+b;
//		System.out.println(mc.add(5, 7));
		
//		Calculator c=(int a,int b)->System.out.println(a-b);
//		c.sub(78, 3);
		
//		Calculator c=()->{
//			int a=89,b=4;
//			System.out.println(a*b);
//		};
//		c.mul();
//		
		
	Calculator c=()->{
		int a=5,b=2;
		return (float)a/b;
	};
	System.out.println(c.div());
	}

	
}

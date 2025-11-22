package com.mph.Maven22Project;

import java.util.Arrays;

public class MainName {

	public static void main(String[] args) {
//		Name nm=()->System.out.println("Ashwini");
//		nm.printName();
//		
//		Name ni=(String str)->{
//			System.out.println(new StringBuffer(str).reverse().toString());
//		};
//		ni.stringReverse("ashwini");
		
//		Name ni=(int num)->System.out.println(num%2==0?"even":"odd");
//		ni.isEven(6);
		
//		Name ni=(int arr[])->{
//			for(int i:arr)
//				System.out.println(i*i);
//		};
//		int arr[]= {1,2,3,4,5};
//		ni.squareNum(arr);
		
//		String arr[]= {"ashwini","prathith","arjun"};
//		Name ni=(String arr1[])->{
//			Arrays.sort(arr);
//			for(String i:arr)
//				System.out.println(i);
//			
//		};
//		
//		ni.sortStrings(arr);
		
		String arr1[]= {"ashwini","prathith","arjun"};
		Name ni=(String arr[])->{
			int length[]=new int[arr.length];
			for(int i=0;i<arr.length;i++) {
				length[i]=arr[i].length();
			}
			return length;
		};
		int len[]=ni.findLength(arr1);
		for(int i=0;i<len.length;i++) {
			System.out.println(len[i]);
		}
		

	}

}

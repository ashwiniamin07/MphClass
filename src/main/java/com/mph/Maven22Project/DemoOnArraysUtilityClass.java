package com.mph.Maven22Project;

import java.util.Arrays;

public class DemoOnArraysUtilityClass {

	public static void main(String[] args) {
		int arr[]= {100,39,30,40};
		int brr[]= {100,39,30,40};
		System.out.println(Arrays.toString(arr));
		Arrays.sort(arr);
		for(int ele:arr) {
			System.out.println(ele);
		}
		System.out.println(Arrays.binarySearch(arr, 39));
		Arrays.sort(brr);
		System.out.println(Arrays.equals(arr, brr));
		
		int crr[]=Arrays.copyOf(arr, 10);
		for(int i:crr)
				System.out.println(i);
		Arrays.fill(arr, 78);
		for(int n:arr)
			System.out.println(n);

	}
	
}

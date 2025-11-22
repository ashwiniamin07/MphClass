package com.mph.Maven22Project;

public class StringException {
	public static void extractString(String str) {
//		try{
//			System.out.println(str.charAt(0));
//		}catch(NullPointerException ne) {
//			ne.printStackTrace();
//		}catch(RuntimeException rn) {
//			rn.printStackTrace();
//		}
			if(str==null)
				throw new NullPointerException();
			else
				System.out.println(str.charAt(5));
		
	}

	public static void main(String[] args) {
		String str=null;
		extractString( str);
		System.out.println("Application Completed");
		

	}

}

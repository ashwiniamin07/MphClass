package com.mph.Maven22Project;

import java.util.StringJoiner;
import java.util.StringTokenizer;

public class MutableStrings {

	public static void main(String[] args) {
		StringBuffer buff=new StringBuffer();
		buff.append("Ashwini");
		buff.append("Anvitha");
		buff.append("Prathith");
		System.out.println(buff);
		System.out.println(buff.capacity());
		StringBuffer sbf=new StringBuffer("name");
		System.out.println(sbf.capacity());
		
		StringBuilder sbl=new StringBuilder("Swapna Motupally");
		//sbl.replace(1, 3, "xyz");
		sbl.replace(7, 13, "******");
		System.out.println(sbl);
		String str="apple,banana,oramge,pineapple";
		StringTokenizer tokenizer=new StringTokenizer(str,",");
		while(tokenizer.hasMoreTokens())
			System.out.println(tokenizer.nextToken());
		
		StringJoiner sj=new StringJoiner(",");
		sj.add("swapna");
		sj.add("ram");
		sj.add("raj");
		System.out.println(sj);
	}

}

package com.reverse;

public class Reverse {
	public static void main(String[] args) {
		
	
	String s="sauru";
	String rev="";
	
	for(int i=s.length()-1;i>=0;i--)
	{
		rev=rev+s.charAt(i);
	}
	System.out.println(rev);
	}
}

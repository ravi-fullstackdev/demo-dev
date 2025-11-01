package com.demo;

import java.util.List;

class User {
	 
	 private String name;
	 
	 private List<String> names;
	 
	 

	public User(String name) {

		// TODO Auto-generated constructor stub
	  this.name = name;
	}

	@Override
	public String toString() {
		return "User [name=" + name + "]";
	}
	
	


	 
 }
public class MyTry {

	public static void main(String[] args) {
		
	   String literal = "123";	
	   
	   int sum = 12345;
	   
	   String sumsum = String.valueOf(sum);
	   
	   String best = sumsum.concat("6");
	   System.out.println(best);
		
	   int n = Integer.parseInt(literal);
	   
	   System.out.println(n);
		
	}
}

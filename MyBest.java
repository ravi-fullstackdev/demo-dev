package com.demo;

public class MyBest {
	public static void main(String[] args) {
		
		int arr[]= {1,3,4,5};
		
		int n = 5;
		
		int sum = n*(n+1)/2;
		
		int value =0;
		
	for(int i=0;i<arr.length;i++) {
		
		value = value + arr[i];
		
	}
	int second = sum - value;
	
	System.out.println(value);
	System.out.println(second);
	
	
	}
}

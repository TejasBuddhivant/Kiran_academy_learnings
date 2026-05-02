package com.ExceptionClasses;

import java.util.Scanner;

public class QuestionNo1 {
	public void checkDuplicate(int arr[],int index,int value)throws DuplicateValue {
      for(int i=0;i<=index;i++) {
    	  if(arr[i]==value) {
    		  throw new DuplicateValue("Duplicate Value");
    	  }
      }
	}
	public void ArrayAccept(){
		int arr[]=new int[5];
		Scanner sc= new Scanner(System.in);
		try {
		for(int i=0;i<=arr.length;i++) {
			int num=sc.nextInt();
		checkDuplicate(arr,i,num);
		arr[i]=num;
		}
		}
		catch(DuplicateValue E) {
			System.out.println("Error "+E.getMessage());
		}
		
	}
public static void main(String[] args) {
	QuestionNo1 o1= new QuestionNo1();
	System.out.println("Enter number");
	o1.ArrayAccept();
}
}

package com.ScannerClasses;

import java.util.Scanner;

public class GetingEveryInput {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter The Number");
        int no= s.nextInt();
        
        System.out.println("Enter the float Number");
        float fno= s.nextFloat();
        
        System.out.println("Enter the double Number");
        double dno= s.nextDouble();
        
        
        System.out.println("Enter the long Number");
        long lno=s.nextLong();
        
        System.out.println("Enter the byte Number");
        byte bno= s.nextByte();
        
        System.out.println("Enter the boolean value");
        boolean boono = s.nextBoolean();
        
        System.out.println("Enter the Name");
        String S=s.next();
        
        System.out.println("Enter the short Number");
        short sno= s.nextShort();
	}

}

package com.Saturday.Looping;

import java.util.Scanner;

public class QuestionNo2 {
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter no");
	int Uno= sc.nextInt();
	int num = 1, k = 1;   // factorial must start from 1
    while (k <= Uno) {
        num *= k;
        k++;
    }
    System.out.println(num);
}
}

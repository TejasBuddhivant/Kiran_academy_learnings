package com.QuestionRandom;

public class PerfectNumber {
    public static void main(String[] args) {
        int no=28;
        int sum=0;
        for(int i=1;i<=no/2;i++){
            if(no%i==0) {
                sum += i;
            }
        }
        if(sum==no){
            System.out.println("it is  perfect");
        }
        else {
            System.out.println("Its not perfect");
        }
    }
}

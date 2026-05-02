package com;

import java.util.Scanner;

public class test {

    public void HightsElement(){
        int a[] = {1,4,56,6,77,1};
        int max=0;
        int next=a.length-1;
        for(int i=0;i<a.length-1;i++){
            if(a[i]>a[next]){
                max=a[i];
            }
            else{
                max=a[next];
                next--;
            }
        }
            System.out.println(max);
    }
    public static void main(String[] args) {
//        String c="Hello",d="hello";
//        if(c.equalsIgnoreCase(d)){
//            System.out.println("equals");
//        }
//        else {
//            System.out.println("not equals");
//        }
        test t1=new test();
        t1.HightsElement();
//    for(int i=c.length()-1;i>=0;i--)
//    {
//        System.out.println(c.charAt(i));
//    }
    }
}

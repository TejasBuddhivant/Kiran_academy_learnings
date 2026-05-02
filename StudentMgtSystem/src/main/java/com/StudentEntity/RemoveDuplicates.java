package com.StudentEntity;

public class RemoveDuplicates {
    public static void main(String[] args) {
        String originalString="Tejass";
                char a[]=new char[10];
String newString=null;
        int last=originalString.length()-1;
        for (int i=0;i<originalString.length()-1;i++){
            if(originalString.charAt(i)!=originalString.charAt(last)){
//                =originalString.charAt(i);
                System.out.println(originalString.charAt(i));
//                newString.originalString.charAt(i);
                a[i]=originalString.charAt(i);

            }else {
                System.out.println("duplicate goted");
            }

        }
    }
}

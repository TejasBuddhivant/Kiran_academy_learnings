package com.ThreadsInJava;

public class PracticeNo2 extends  Thread{
    public static void main(String[] args) {
        System.out.println("Line 1");
        System.out.println(Thread.MAX_PRIORITY);
        System.out.println(Thread.NORM_PRIORITY);
        System.out.println(Thread.MIN_PRIORITY);
        System.out.println("\n\n");
PracticeNo2 e= new PracticeNo2();
        System.out.println(e.getPriority());
        System.out.println();
        Thread.currentThread().setPriority(7);
        System.out.println(Thread.currentThread().getPriority());
        System.out.println(e.getPriority());
        System.out.println("Line 2");
    }
}

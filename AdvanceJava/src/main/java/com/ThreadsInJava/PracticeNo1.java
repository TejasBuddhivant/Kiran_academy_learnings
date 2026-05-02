package com.ThreadsInJava;

//public class PracticeNo1 extends  Thread {
    public class PracticeNo1 implements Runnable{
    @Override
   public void run(){
        try {
            for (int i = 0; i <= 5; i++) {
                System.out.println("Blingggg");
                Thread.sleep(999);
            }
        } catch (InterruptedException e) {

            System.out.println(e);
        }

    }
    public static void main(String[] args) {
//        System.out.println("Line 1");
//        PracticeNo1 e =new PracticeNo1();
//        for(int i=0;i<=5;i++) {
//            System.out.println("Zing");
//        }
//
//        e.start();
//        e.setPriority(10);
//        System.out.println("Line 2");


//        We are creating a thread object using runnable interface its a functional interface

        PracticeNo1 j1=new PracticeNo1();
//        j1.run();
        Thread t1=new Thread(j1);
        t1.start();
        System.out.println("end");

    }
}

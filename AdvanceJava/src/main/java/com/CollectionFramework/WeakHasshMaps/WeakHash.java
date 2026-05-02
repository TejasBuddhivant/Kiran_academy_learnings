package com.CollectionFramework.WeakHasshMaps;

import java.lang.ref.WeakReference;

public class WeakHash {
    private int No;
    private String Name;
    public void NaamKaran(){
        WeakHash ab=new WeakHash(12,"Tejas");
        WeakReference<WeakHash> a= new WeakReference<>(ab);
        System.out.println(ab);
        System.out.println(a.toString());
        System.gc();
        TenSecond();
        System.out.println(ab);
        System.out.println(a.toString());
    }

    public void TenSecond(){
        System.out.println("Running Application");
        try{
            Thread.sleep(10000);
            System.out.println("Ready");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    public static void main(String[] args) {
        WeakHash q1=new WeakHash();
        q1.NaamKaran();
    }
    public WeakHash() {

    }

    public WeakHash(int no, String name) {
        No = no;
        Name = name;
    }

    @Override
    public String toString() {
        return "WeakHash{" +
                "Name='" + Name + '\'' +
                ", No=" + No +
                '}';
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public int getNo() {
        return No;
    }

    public void setNo(int no) {
        No = no;
    }
}

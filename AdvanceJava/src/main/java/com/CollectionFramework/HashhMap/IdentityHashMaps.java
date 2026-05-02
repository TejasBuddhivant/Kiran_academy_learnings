package com.CollectionFramework.HashhMap;

import java.util.HashMap;

public class IdentityHashMaps {
    public static void main(String[] args) {
        String a= new String("Tejas");
        String b= new String("Tejas");
        HashMap<String, Integer> newMap= new HashMap<>();
        newMap.put(a,1);
        newMap.put(b,2);
        System.out.println(newMap);
    }
}

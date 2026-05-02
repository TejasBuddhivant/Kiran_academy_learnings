package com.CollectionFramework.HashhMap;

import java.util.HashMap;
import java.util.Map;

public class HashMapEquealMethods {
    public static void main(String[] args) {
        HashMap<Employee, String> map1=new HashMap<>();
        Employee E1= new Employee("Tejas",23);
        Employee E2= new Employee("Kunal",49);
        Employee E3= new Employee("Soma",48);
        map1.put(E1,"Developer");
        map1.put(E2,"Team Lead");
        map1.put(E3,"Tester");

        System.out.println("HashMap Size: " + map1.size());
        System.out.println("Value for p1: " + map1.get(E1));
        System.out.println("Value for p3: " + map1.get(E3));

        map1.put(E1,"Developer");
        map1.put(E2,"Team Lead");
        map1.put(E3,"Tester");

        System.out.println("HashMap Size: " + map1.size());
        System.out.println("Value for p1: " + map1.get(E1));
        System.out.println("Value for p3: " + map1.get(E3));


        Map<String, Integer> map = new HashMap<>();
        map.put("Shubham", 90); // hashcode1 --> index1
        map.put("Neha", 92); // hashcode2 --> index2
        map.put("Shubham", 99);
    }
}


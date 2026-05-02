package com.CollectionFramework.HashhMap;

import java.util.*;

public class HashMaps {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<Integer, String>();
        map.put(12,"Tejas");
        map.put(34,"Ganesh");
        map.put(59,"Buddhivant");
        System.out.println(map.hashCode());
        map.computeIfPresent(12,(integer, s) -> s.toLowerCase());
        System.out.println(map.get(12));
        System.out.println(map.get(34));
        System.out.println(map.get(59));
    }
}

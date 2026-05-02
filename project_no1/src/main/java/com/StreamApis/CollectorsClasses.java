package com.StreamApis;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CollectorsClasses {
public static void main(String[] args) {
	List<String> list= Arrays.asList(
			"Tejas","Tejas",
			"kunal",
			"somanath"
			);
	System.out.println(list.stream().filter(x->x.startsWith("T")).distinct().collect(Collectors.toList()));

    System.out.println(list.stream().collect(Collectors.groupingBy(String::length)));
}
}

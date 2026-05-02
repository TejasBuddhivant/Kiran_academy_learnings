package com.CollectionFrameWork.Class;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample {
public static void main(String[] args) {
	ArrayList list1= new ArrayList();
	ArrayList list2= new ArrayList();
	 System.out.println(list1.size());
	 System.out.println(list1.isEmpty());
	 System.out.println();
	 int y=100;
	 list1.add(y);
	 list1.add(false);
	 list1.add(2000);
	 list1.add(33.11);
	 list1.add("mango");
	 list1.add("null");
	 list1.add("A");
	 list1.add("B");
	 list1.add(2000);
	 System.out.println(list1);
	 list1.add(3,"aPPLE");
	 System.out.println(list1);
	 System.out.println();
	 System.out.println(list1.size());// to check the size of list
	 System.out.println(list1.isEmpty());// to check the list is empty or not
//	 list1.clear();
	 System.out.println(list1.size());
	 System.out.println(list1.isEmpty());

	 
	 list2.add("A");
	 list2.add("B");
	 list2.add("C");
	 list2.add("D");//adding the value in the array list
	 list2.add("E");
	 list2.add("F");
//	 list1.addAll(list2);
	 list1.addAll(list2);//adding the new list in previous list
	 System.out.println(list1);
	 
	 Object o=null;
	 o=list1.remove(5);//for removing the eliment of particular eliment
	 System.out.println(o);
	 
	 boolean b=false;
	 b=list1.remove(33.11);//for removing the particular element from arraylist
	 System.out.println(b);
	 System.out.println(list1);

//	 list1.removeAll(list2);// for removing the duplicate values in the list one that are contains in list 2
//	 System.out.println(list1);
	 
	 
//	 list1.retainAll(list2);//it store duplicate value only inside the list and remove other elements
//	 System.out.println(list1);
	 
	 System.out.println("-------------");
//	 boolean b1= list1.contains(list2);//it checks in list that all elements of list2 is are present or not if it contains other than that 
//	 System.out.println(b1);
	 
	 int index=0;
	 
	 index=list1.indexOf("null");
	 System.out.println(index);
	 index=list1.lastIndexOf("B");
	 System.out.println(index);
	 List list3= list1.subList(2, 7);// in
	 System.out.println(list3);
}
}

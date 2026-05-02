package com.Constructor.HomeWork;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class PrintList {
public static void main(String[] args) {
	ArrayList list1 =new ArrayList();
	 list1.add(false);
	 list1.add(2000);
	 list1.add(33.11);
	 list1.add("mango");
	 list1.add("null");
	 list1.add("A");
	 list1.add("B");
	 list1.add(2000);
	 PrintList.ShowArrayByItr(list1);
	 PrintList.ShowArrayByListItr(list1);

}

public static void ShowArrayByItr(ArrayList list) {
	System.out.println("Iterator interface ");
	Iterator it= list.iterator();
	while(it.hasNext()) {
		Object o=it.next();
		System.out.println(o);
	}
	
}
	public static void ShowArrayByListItr(ArrayList list) {
		System.out.println("List Iterator interface ");
		ListIterator it= list.listIterator();
		while(it.hasNext()) {// it will print it one to end
			Object o=it.next();
			System.out.println(o+" Index of list"+it.nextIndex());
			
		}
		System.out.println();
		while(it.hasPrevious()) {// this will print this in reverse order
			Object o=it.previous();
			System.out.println(o+" index of"+it.previousIndex());
		}
}
}

package com.CollectionFrameWork.Class;

import java.util.Comparator;

public class SortCollection implements Comparator<Player> {

	@Override
	 public int compare(Player o1, Player o2) {
		if(o1.getPage()<=o2.getPage())
			return -1;
		else if(o1.getPage()>=o2.getPage())
			return 1;
		else
		return 0;
	 }
	
	
}

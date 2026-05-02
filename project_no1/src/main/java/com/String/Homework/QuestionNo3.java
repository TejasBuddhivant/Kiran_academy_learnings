package com.String.Homework;

public class QuestionNo3 {
public int SpaceCount(String s) {
	int count=0;
	for(int i=0;i<s.length();i++) {
		if(s.charAt(i)==' ') {
			count++;
		}

	}
	return count;
}
}

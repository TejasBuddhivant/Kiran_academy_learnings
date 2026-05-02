package com.String.Homework;

public class QuestionNo4 {
		public int CheckVowelsCount(String s) {
			String s1= s.toLowerCase();
			int count =0;
			for(int i=0;i<s.length();i++) {
				if(s1.charAt(i)==('a')) {
					count++;
				}
				else if(s1.charAt(i)==('e')) {
					count++;

				}
				else if(s1.charAt(i)==('i')) {
					count++;

				}
				else if(s1.charAt(i)==('o')) {
					count++;

				}
				else if(s1.charAt(i)==('u')) {
					count++;
				}
			}
			return count;
		}
}

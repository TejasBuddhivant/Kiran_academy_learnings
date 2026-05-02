package com.String.Homework;

public class QuestionNo14 {
	public void Panagram(String s) {
		
		String s1="", so=s.replaceAll(" ", "").toLowerCase();
	    for(char c='a';c<='z';c++) {
	    	boolean Panagram=false;
	    for(int i=0;i<so.length();i++) {
	    	
	    	if(c==so.charAt(i)) {
	    		Panagram= true;
	    		break;
	    	}
	    }	    
	    if(Panagram) {
	    	System.out.println("Its panagram");
	    break;}
	    else {
	    	System.out.println("Its not panagram");
	    break;}
	    }
	
	    System.out.println(s1);

	}
}

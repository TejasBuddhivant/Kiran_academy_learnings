package com.Abstraction;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class MainClass {
	  public static void main(String[] args) throws Exception {
		  FileInputStream fis = new FileInputStream("child.ser");
		     ObjectInputStream ois = new ObjectInputStream(fis);
	        ChildNo1 s = (ChildNo1) ois.readObject(); // without new
	        s.AcceptProperties();

	         
	    }
	}

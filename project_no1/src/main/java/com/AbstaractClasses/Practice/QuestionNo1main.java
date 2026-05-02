package com.AbstaractClasses.Practice;

/*write a java program to create an abstract class animal with an abstract method called sound().create subclasses lion and tiger that extend the animal class and implement the sound() method to make a spec9fic sound for each animal
 * 
 */
public class QuestionNo1main extends Lion{
public static void main(String[] args) {
	Lion a1= new QuestionNo1main();
	a1.Sound();
	Tiger a2= new Tiger();
	a2.Sound();
}
}

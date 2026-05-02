package com.StreamApis;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PracticeA1 {

	//lamda expression are used to minimalize the code and easily understanding
	
	// it is used only for functional interfaces 
	
	public static void main(String[] args) {
		MathOperations Add=(a,b)->a+b;
		MathOperations Minus=(a,b)->a-b;
		System.out.println(Add.Operation(2, 5));
		System.out.println(Minus.Operation(2, 5));
		
		Predicate<String>StratwithT=x->x.toLowerCase().startsWith("t");
		Predicate<String>EndwithS=x->x.toLowerCase().endsWith("s");

//		System.out.println(StratwithT.test("Tejas"));
//		System.out.println(EndwithS.test("Teja"));
		
		
		Predicate<String> Str= x -> x.isEmpty();
//		System.out.println(Str.test("   "));
		
		Function<String, String> Fun= x-> x.concat("Delulu");
//		System.out.println(Fun.apply("Aura "));
				
		Consumer<String> Con= t->System.err.println(t+" Aura + +");
		Con.accept("Tejas");
		
		Supplier<Integer> Sup= () -> 2;
//		System.out.println(Sup.get());
		
		
		//We are practicing the stream api today  1-22-2026
		ArrayList<Integer> List= new ArrayList();
		
		List.add(23);
		List.add(12);
		List.add(34);
		List.add(38);
		List.add(100);
//        System.out.println(List.stream().count());//count method is use to count the 
//        System.out.println(List.removeIf(x->x%2==0));
        
        
        // functional interface combined example 
        Predicate<Integer>	Iseven= x-> x%2==0;
        Function<Integer, Integer> Sq= x-> x*x;
        Supplier<Integer> Numbers= ()->100;
        Consumer<Integer> Show= x->System.out.println("Sqare of"+Numbers.get()+" Is :"+x);
//        if(Iseven.test( Numbers.get())) {
//        	Show.accept(Sq.apply(Numbers.get()));
//        }
        
//        Function<Integer, Integer> OneToFive=(x)->{
//        	for (int i=0;i<=x;i++) {
//        		System.out.println(i);
//			}
//        	return x;
//        };
//        System.out.println(OneToFive.apply(5));
//        OneToFive.apply(5);
//		
//        String A1[]={"ram","sham","ghansham"};
//        for(int i=0;i<A1.length;i++) {
//        	
//        	System.out.println(A1[i]);
//        }
//        
//        List<String> list = Arrays.asList("tejas","soma","kunal");
//        list.forEach(System.out::println);//lamda expresion
//        
//        List<String> list= Arrays.asList("Tejas","Tejas","Soma","Kunal");
//        System.out.println(list.stream().filter(x->x.startsWith("T")).distinct().count());
//        
//        
//        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");
//
//        Stream<String> stream = names.stream()
//                .filter(name -> {
//                    System.out.println("Filtering: " + name);
//                    return name.length() > 3;
//                });
//
//        System.out.println("Before terminal operation");
//
//        List<String> result = stream.collect(Collectors.toList());
//
//        System.out.println("After terminal operation");
//        System.out.println(result);

        //---------------------Terminal operations -----------------------
        
        List<Integer> List2= Arrays.asList(1,4,5,6,7,7,2,3);
////        System.out.println(List2.stream().min(Comparator.naturalOrder()));// this is using inbuild methods of camparator operator
//        System.out.println(List2.stream().min((x1,x2)->x1-x2));//this is using lamba expresions 
//        System.out.println(List2.stream().max(Comparator.naturalOrder()));
//        Stream.iterate(0,x->x+1).skip(12).limit(9).forEach(System.out::println);
//       
        

//        System.out.println(Stream.iterate(1, x -> x + 1).skip(10).limit(100).count());

        
        //peek -> it performs a action on each element that iterate thorw the stram like a running the loop on every element on stream
//   Stream.iterate(1, x -> x + 1).skip(10).limit(10).peek(System.out::println).count();
//	}
        
        
        //Flat map -> it is use for 2d list to do list to flat stram like one stream 
        
        List<List<String>> ToUpperStr=Arrays.asList(Arrays.asList("tejas","kunal","somanath"));
        System.out.println(ToUpperStr.stream().flatMap(x -> x.stream()).map(x->x.toUpperCase()).toList());

	}}
@FunctionalInterface
interface MathOperations{
	int Operation(int a, int b);
}


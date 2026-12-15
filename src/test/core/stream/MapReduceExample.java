package test.core.stream;

import java.util.Arrays;
import java.util.List;

public class MapReduceExample {
	
	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(1,2,6,3,9,4);
		List<String> words = Arrays.asList("spring","hibernate","jquery");
		
		// find sum
		int sum1  = numbers.stream().mapToInt(i->i).sum();
		System.out.println(sum1);
		
		// using method reference, here sum is a method in Integer class.
		int sum2 = numbers.stream().reduce(Integer::sum).get();
		System.out.println(sum2);

		// using functional interface
		int sum3 = numbers.stream().reduce(0, (a,b)->a+b);
		System.out.println(sum3);
		
		int maxValue = numbers.stream().reduce(0, (a,b)-> a>b?a:b);
		System.out.println(maxValue);
		
		//using method reference
		int maxValueUsingMethodReference = numbers.stream().reduce(Integer::max).get();
		System.out.println(maxValueUsingMethodReference);
		
		//find max length string
		String s = words.stream().reduce((w1,w2) -> w1.length()>w2.length()?w1:w2).get();
		System.out.println(s);
		
	}

}

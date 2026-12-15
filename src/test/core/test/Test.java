package test.core.test;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test {
	public static void main(String[] args) {
		List<Integer> intList = new ArrayList<Integer>();
		intList.add(1);
		intList.add(3);
		intList.add(2);
		intList.add(4);
		System.out.println();
		//Stream.of(1,2,3).filter()
		//intList.stream().filter(n -> n%2==0).collect(Collectors.toList())
		
	}
}

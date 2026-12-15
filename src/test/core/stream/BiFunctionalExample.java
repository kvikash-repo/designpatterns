package test.core.stream;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class BiFunctionalExample implements BiFunction<List<Integer>, List<Integer>, List<Integer>>{

	@Override
	public List<Integer> apply(List<Integer> list1, List<Integer> list2) {
		return Stream.of(list1,list2)
			  .flatMap(List::stream)
			  .distinct()
			  .collect(Collectors.toList());
	}
	
	public static void main(String[] args) {
		List<Integer> list1 = Stream.of(1,3,2,6,4,7,8,9).collect(Collectors.toList());
		List<Integer> list2 = Stream.of(13,5,6,6,4,7,11,9).collect(Collectors.toList());
		
		BiFunction biFunction = new BiFunctionalExample();
		System.out.println("Traditional approach : "+biFunction.apply(list1, list2));
		
		BiFunction biFunction1 = new BiFunction<List<Integer>, List<Integer>, List<Integer>>() {
			@Override
			public List<Integer> apply(List<Integer> l1, List<Integer> l2) {
				return Stream.of(l1,l2)
				  .flatMap(List::stream)
				  .distinct()
				  .collect(Collectors.toList());
			}
		};
		System.out.println("Anonymous approach : "+biFunction1.apply(list1, list2));
		
		
		BiFunction<List<Integer>, List<Integer>, List<Integer>> biFunction2 = (l1,l2) -> {
			return Stream.of(l1,l2)
					  .flatMap(List::stream)
					  .distinct()
					  .collect(Collectors.toList());
		};
		
		System.out.println("Lambda approach : "+biFunction2.apply(list1, list2));
		
		//Real time example
		Map<String, Integer> map = new HashMap<String, Integer>();
		map.put("Vikash", 1000);
		map.put("Nitesh", 2300);
		map.put("Manish", 1100);
		//Either define bifunction or use lamda directly to increase the salary
		map.replaceAll((k,v)-> v+1000);
		System.out.println(map);
	}

}

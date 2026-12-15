package test.core.lambdaInAnonymous;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class EmpService {
	
	public List<Employee> getEmployees(){
	 
		/*Stream<Employee> empStream = Arrays.stream(new Employee[] {new Employee(23l, "vikash", "B", 1200l),
				  new  Employee(21l, "subhash", "A", 1300l),
				  new  Employee(21l, "Nitesh", "B", 1500l),
				  new  Employee(21l, "subhash", "A", 2300l)});

		Stream.of(1,2);
		
		Arrays.sort(new int[] {3,5,1,45});*/
	 
		return	Stream.of(new Employee(23l, "vikash", "B", 1200l),
			  new  Employee(21l, "subhash", "A", 1300l),
			  new  Employee(21l, "Nitesh", "B", 1500l),
			  new  Employee(21l, "subhash", "A", 2300l))
			 .collect(Collectors.toList());
	
	}
}

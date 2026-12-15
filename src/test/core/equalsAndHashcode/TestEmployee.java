package test.core.equalsAndHashcode;

import java.util.HashMap;

public class TestEmployee {
	public static void main(String[] args) {
		Employee emp = new Employee(5,"subhash");
		//Employee emp = new Employee();
		System.out.println("Emp  : "+emp.hashCode());
		Employee emp1 = new Employee(5,"subhash");
		//Employee emp1 = new Employee();
		System.out.println("Emp1 : "+emp1.hashCode());
		
		System.out.println(emp == emp1);
		
		HashMap<Employee, Integer> map = new HashMap<>();
		map.put(emp, 1);
		map.put(emp1, 4);
		
		System.out.println(map.get(emp1));
		/*Integer i = 10;
		System.out.println(i.hashCode());
		i=16;
		System.out.println(i.hashCode());*/
		
	}
}

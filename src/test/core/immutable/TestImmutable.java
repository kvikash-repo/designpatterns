package test.core.immutable;

public class TestImmutable {
	public static void main(String[] args) {
		
		Address address = new Address("rnc", "jharkhand", "india");
		Employee emp = new Employee(2, "vikash",address);
		
		System.out.println(emp); 
		
		emp.getAddress().setCity("hbz");
		System.out.println(emp);
	
		
	}
}

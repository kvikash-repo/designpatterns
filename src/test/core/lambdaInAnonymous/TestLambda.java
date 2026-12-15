package test.core.lambdaInAnonymous;

import java.util.List;

// for any functional interface(which has only one method)
interface Calculator{
	//public void show();
	public int sum(int i,int j);
}

class CalImpl implements Calculator{

	@Override
	public int sum(int i, int j) {
		return i+j;
	}

	/*@Override
	public void show() {
		System.out.println("1");
		
	}*/
	
}

public class TestLambda {
	public static void main(String[] args) {
		/*Calculator c = () -> System.out.println("1");
		c.show();*/
		/*Calculator c = (i,j) -> i+j;
		System.out.println(c.sum(2, 3));*/
		
		/*List<Employee> employess = new EmpService().getEmployees();
		System.out.println(employess.stream().filter(e -> e.getDept().equals("B")).map(s -> s.getSalary()).mapToLong(i->i).average().getAsDouble());*/
		
		
	}
}

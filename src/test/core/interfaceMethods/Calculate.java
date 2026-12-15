package test.core.interfaceMethods;

import java.util.function.Consumer;
import java.util.stream.Stream;

public class Calculate implements Consumer<Integer>{

	@Override
	public void accept(Integer value) {
		System.out.println("Value : "+value);
	}
	
	public static void main(String[] args) {
		Consumer consumer = new Calculate();
		
		Stream.of(1,2,3).forEach(consumer);
		
		// OR
		Consumer con = t -> System.out.println("--"+t);
		con.accept(10);
		
		// interface static method is called directly using interface name
		System.out.println(TestInterface1.getSquare());
	}

}

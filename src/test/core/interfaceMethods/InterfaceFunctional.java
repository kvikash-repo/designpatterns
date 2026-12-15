package test.core.interfaceMethods;

//Any interface with a SAM(Single Abstract Method) is a functional interface,
//and its implementation may be treated as lambda expressions.

//Note that Java 8's default methods are not abstract and do not count;
//a functional interface may still have multiple default methods. 
//We can observe this by looking at the Function's documentation.


//-- functional interfaces can contain only one abstract method.
//-- However, they can include any quantity of default and static methods. 

//not mandatory but ensure interface has only one method or default method
@FunctionalInterface 
public interface InterfaceFunctional {
	public void show(); // only one abstract method
	// e.g, 1. Consumer, 2. Supplier, 3. Predicate, 4. Runnable, 5. Callable
	public default void display() {
		System.out.println("display");
	}
	
	public static void display1() {
		System.out.println("static display");
	}
}

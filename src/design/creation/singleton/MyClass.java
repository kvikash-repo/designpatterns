package design.creation.singleton;

public class MyClass {
	private MyClass(){
		
	}
	public static MyClass getInstance(){
		System.out.println("getInstance");
		return new MyClass();
	}
	
}

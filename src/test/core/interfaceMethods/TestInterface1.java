package test.core.interfaceMethods;

// these many modifiers can be prefixed with method public, static, default, abstract
public interface TestInterface1 {
	
	public int square();
	
	static int getSquare() {
		return 0;
	}
	
	default void show(){ // after java 8 to support backward compatiblity of interfaces
		System.out.println("TestInterface1 show().."); //
	}
	
	public abstract void getArea();
}

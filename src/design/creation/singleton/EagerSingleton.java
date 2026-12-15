package design.creation.singleton;

public class EagerSingleton {
	private static EagerSingleton uniqueInstance = new EagerSingleton(); // thread safe guaranteed but rely on 
																		// JVM to create
	private EagerSingleton(){
		
	}
	
	public static EagerSingleton getInstance(){
		return uniqueInstance;
	}
	
}

package design.creation.singleton;

public class SimpleSingleton {
	private static SimpleSingleton uniqueInstance;
	private SimpleSingleton(){
		
	}
	public static SimpleSingleton getInstance(){
		System.out.println("getInstance");
		if(uniqueInstance == null){
			uniqueInstance = new SimpleSingleton();
		}
		return uniqueInstance;
	}
	
}

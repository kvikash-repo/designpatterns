package design.creation.singleton;

public class SynchronizedSingleton {
	private volatile static SynchronizedSingleton uniqueInstance;// solves visiblity problem
	
	private SynchronizedSingleton(){}
	
	public static synchronized SynchronizedSingleton getInstance(){ // when multiple threads calls getInstance 
		if(uniqueInstance == null){									// and may cause performance overhead.
			uniqueInstance = new SynchronizedSingleton();
		}
		return uniqueInstance;
	}

}

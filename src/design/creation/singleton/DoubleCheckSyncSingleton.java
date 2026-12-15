package design.creation.singleton;

public class DoubleCheckSyncSingleton {
	private volatile static DoubleCheckSyncSingleton uniqueInstance;
	
	//The volatile keyword ensures that multiple threads 
	//handle the uniqueInstance variable correctly when it 
	//is being initialized to the Singleton instance
	
	private DoubleCheckSyncSingleton(){}
	
	public static DoubleCheckSyncSingleton getInstance(){
		if(uniqueInstance == null){
			synchronized (DoubleCheckSyncSingleton.class) { //Note we only synchronize the first time through!
				//Once in the block, check again and 
				//if still null, create an instance.
				if(uniqueInstance == null){
					uniqueInstance = new DoubleCheckSyncSingleton();
				}
			}
		}
		return uniqueInstance;
	}
}

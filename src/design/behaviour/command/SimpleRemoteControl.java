package design.behaviour.command;

public class SimpleRemoteControl { // This class acts as a invoker, it will be passed a command object that can be used to make requests
	Command slot;
	public SimpleRemoteControl(){}
	
	public void setCommand(Command command){
		slot = command;
	}
	
	public void buttonWasPressed(){
		slot.execute();
	}
}

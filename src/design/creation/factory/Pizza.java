package design.creation.factory;

import java.util.ArrayList;

public abstract class Pizza {
	String name;
	String dough;
	String sauce;
	ArrayList<String> toppings = new ArrayList<>();
	
	void prepare(){
		System.out.println("Preparing.. : "+name);
		System.out.println("Tossing dough..");
		System.out.println("Adding souce..");
		System.out.println("Adding toppins..");
		for(int i=0;i<toppings.size();i++){
			System.out.println(" "+toppings.get(i));
		}
	}
	
	void bake(){
		System.out.println("Bake for 25 mins.");
	}
	
	void cut(){
		System.out.println("Cutting the pizza into diagonal slices");
	}
	
	void box(){
		System.out.println("Place pizza into official PizzaStore Box");
	}
	
	public String getName(){
		return name;
	}
}

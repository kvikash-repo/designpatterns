package design.creation.abstractFactory;

import java.util.ArrayList;

public abstract class Pizza {
	String name;
	 Dough dough;
	 Sauce sauce;
	 Veggies veggies[];
	 Cheese cheese;
	 Pepperoni pepperoni;
	 Clams clam;
	
	 abstract void prepare();
	
	void bake(){
		System.out.println("Bake for 25 mins.");
	}
	
	void cut(){
		System.out.println("Cutting the pizza into diagonal slices");
	}
	
	void box(){
		System.out.println("Place pizza into official PizzaStore Box");
	}
	
	void setName(String name) {
		 this.name = name;
	}
	
	public String getName(){
		return name;
	}
}

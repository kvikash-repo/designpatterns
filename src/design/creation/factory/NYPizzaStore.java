package design.creation.factory;

public class NYPizzaStore extends PizzaStore{

	Pizza createPizza(String type) {
		if(type.equals("cheese")){
			return new NYStyleCheesePizza();
		}/*else if(type.equals("pepperoni")){
			return NYStylePepperoniPizza();
		}else if(type.equals("clam")){
			return NYStyleClamPizza();
		}else if(type.equals("veggie")){
			return NYStyleVeggiePizza();
		}*/else return null;
	}

}

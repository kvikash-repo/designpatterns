package design.creation.factory;

public class ChicagoPizzaStore extends PizzaStore {

	Pizza createPizza(String type) {
		if(type.equals("cheese")){
			return new ChicagoStyleCheesePizza();
		}/*else if(type.equals("pepperoni")){
			return ChicagoStylePepperoniPizza();
		}else if(type.equals("clam")){
			return ChicagoStyleClamPizza();
		}else if(type.equals("veggie")){
			return ChicagoStyleVeggiePizza();
		}*/else return null;
	}

}

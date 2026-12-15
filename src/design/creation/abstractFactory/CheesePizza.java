package design.creation.abstractFactory;

public class CheesePizza extends Pizza {

	PizzaIngredientFactory ingredientFactory;
	 public CheesePizza(PizzaIngredientFactory ingredientFactory) {
	 this.ingredientFactory = ingredientFactory;
	 }

	 //creating families of dependent objects
	@Override
	void prepare() {
		System.out.println("Preparing " + name);
		 dough = ingredientFactory.createDough();
		 sauce = ingredientFactory.createSauce();
		 cheese = ingredientFactory.createCheese();
	}

}

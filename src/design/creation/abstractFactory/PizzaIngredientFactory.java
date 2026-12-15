package design.creation.abstractFactory;

/**
 *  Abstract factory -
 * 	declares methods for creating abstract products
 */
public interface PizzaIngredientFactory {
	 public Dough createDough();
	 public Sauce createSauce();
	 public Cheese createCheese();
	 public Veggies[] createVeggies();
	 public Pepperoni createPepperoni();
	 public Clams createClam();
}

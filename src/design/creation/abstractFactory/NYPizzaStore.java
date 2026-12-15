package design.creation.abstractFactory;

public class NYPizzaStore extends PizzaStore {

	protected Pizza createPizza(String item) {
		 Pizza pizza = null;
		 //get the factory
		 PizzaIngredientFactory ingredientFactory =  new NYPizzaIngredientFactory();
		 if (item.equals("cheese")) {
			 pizza = new CheesePizza(ingredientFactory);   // provides series or related or family of 
			 pizza.setName("New York Style Cheese Pizza"); // cheese pizza based on ingredient factory, here 
			 											   // ingredient factory is NY ingredient factory.
		 } else if (item.equals("veggie")) {
			/* pizza = new VeggiePizza(ingredientFactory);
			 pizza.setName("New York Style Veggie Pizza");*/
		 } else if (item.equals("clam")) {
			 /*pizza = new ClamPizza(ingredientFactory);
			 pizza.setName("New York Style Clam Pizza");*/
		 } else if (item.equals("pepperoni")) {
			 /*pizza = new PepperoniPizza(ingredientFactory);
			 pizza.setName("New York Style Pepperoni Pizza");*/
		 } 
		 return pizza;
	}
}

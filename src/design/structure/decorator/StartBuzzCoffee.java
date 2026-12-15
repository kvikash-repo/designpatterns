package design.structure.decorator;

public class StartBuzzCoffee {
	public static void main(String[] args) {
		Beverage bev1 = new DarkRoast();
		System.out.println(bev1.getDescription() +" Cost : "+bev1.cost());
		
		Beverage bev2 = new Mocha(bev1);
		System.out.println(bev2.getDescription() +" Cost : "+bev2.cost());
		
		bev2 = new Whip(bev2);
		System.out.println(bev2.getDescription() +" Cost : "+bev2.cost());
		
		bev2 = new Soy(bev2);
		System.out.println(bev2.getDescription() +" Cost : "+bev2.cost());
	}
	
}

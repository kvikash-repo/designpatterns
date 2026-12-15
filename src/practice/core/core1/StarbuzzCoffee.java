package practice.core.core1;

public class StarbuzzCoffee {
    public static void main(String[] args) {
        Beverage beverage = new DarkRoast();
        beverage.description();
        Beverage beverage1 = new Mocha(beverage);
    }
}

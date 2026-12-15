package practice.core.core1;

public class DarkRoast implements Beverage{
    @Override
    public String description() {
        System.out.println("Darkroast description");
        return "Darkroast description";
    }

    @Override
    public double cost() {
        System.out.println("Darkroast cost Rs 2.0");
        return 2.0;
    }
}

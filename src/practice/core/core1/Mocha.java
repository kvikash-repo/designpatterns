package practice.core.core1;


public class Mocha extends CondimentsDecorator {
    Beverage beverage;
    public Mocha(Beverage beverage){
        this.beverage = beverage;
    }

    //@Override
    public String description() {
        System.out.println(beverage.description()+"Mocha");
        return beverage.description()+"Mocha";
    }

    @Override
    public double cost() {
        System.out.println("Mocha cost 7.0");
        return beverage.cost()+5.0;
    }
}

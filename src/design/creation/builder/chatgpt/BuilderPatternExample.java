package design.creation.builder.chatgpt;

public class BuilderPatternExample {
    public static void main(String[] args) {
        // Building a house with all features
        House luxuryHouse = new House.HouseBuilder()
                .setWalls(4)
                .setWindows(10)
                .setGarage(true)
                .setSwimmingPool(true)
                .setGarden(true)
                .build();

        System.out.println(luxuryHouse);

        // Building a simpler house
        House simpleHouse = new House.HouseBuilder()
                .setWalls(4)
                .setWindows(5)
                .setGarage(false)
                .setSwimmingPool(false)
                .setGarden(true)
                .build();

        System.out.println(simpleHouse);
    }
}

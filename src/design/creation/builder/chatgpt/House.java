package design.creation.builder.chatgpt;

// Step 1: Create the Product class
class House {
    private int walls;
    private int windows;
    private boolean hasGarage;
    private boolean hasSwimmingPool;
    private boolean hasGarden;

    // Private constructor to enforce usage of Builder
    private House(HouseBuilder builder) {
        this.walls = builder.walls;
        this.windows = builder.windows;
        this.hasGarage = builder.hasGarage;
        this.hasSwimmingPool = builder.hasSwimmingPool;
        this.hasGarden = builder.hasGarden;
    }

    @Override
    public String toString() {
        return "House [walls=" + walls +
                ", windows=" + windows +
                ", hasGarage=" + hasGarage +
                ", hasSwimmingPool=" + hasSwimmingPool +
                ", hasGarden=" + hasGarden + "]";
    }

    // Step 2: Create the Builder class
    public static class HouseBuilder {
        private int walls;
        private int windows;
        private boolean hasGarage;
        private boolean hasSwimmingPool;
        private boolean hasGarden;

        // Methods to set mandatory and optional attributes
        public HouseBuilder setWalls(int walls) {
            this.walls = walls;
            return this;
        }

        public HouseBuilder setWindows(int windows) {
            this.windows = windows;
            return this;
        }

        public HouseBuilder setGarage(boolean hasGarage) {
            this.hasGarage = hasGarage;
            return this;
        }

        public HouseBuilder setSwimmingPool(boolean hasSwimmingPool) {
            this.hasSwimmingPool = hasSwimmingPool;
            return this;
        }

        public HouseBuilder setGarden(boolean hasGarden) {
            this.hasGarden = hasGarden;
            return this;
        }

        // Method to construct the final product
        public House build() {
            return new House(this);
        }
    }
}



class House {
    private int rooms;
    private String walls;
    private String floor;
    private String garden;
    private String pool;

    public House(HouseBuilder houseBuilder) {
        this.rooms = houseBuilder.rooms;
        this.walls = houseBuilder.walls;
        this.floor = houseBuilder.floor;
        this.garden = houseBuilder.garden;
        this.pool = houseBuilder.pool;
    }

    public int getRooms() {
        return rooms;
    }

    public String getWalls() {
        return walls;
    }

    public String getFloor() {
        return floor;
    }

    public String getGarden() {
        return garden;
    }

    public String getProjectName() {
        return pool;
    }

    @Override
    public String toString() {
        return "Number of rooms: " + rooms + "\nWalls: " + walls + "\nFloor: " +
                floor + "\nGarden: " + garden + "\nPool: " + pool + "\n";
    }

    public static class HouseBuilder {
        private int rooms;
        protected String walls;
        protected String floor;
        protected String garden;
        protected String pool;

        public HouseBuilder() {
            super();
        }

        public HouseBuilder rooms(int rooms) {
            this.rooms = rooms;
            return this;
        }

        public HouseBuilder walls(String walls) {
            this.walls = walls;
            return this;
        }

        public HouseBuilder floor(String floor) {
            this.floor = floor;
            return this;
        }

        public HouseBuilder garden(String garden) {
            this.garden = garden;
            return this;
        }

        public HouseBuilder pool(String pool) {
            this.pool = pool;
            return this;
        }

        public House build() {
            return new House(this);
        }
    }
}
class Main3 {
    public static void main() {
        House house1 = new House.HouseBuilder().rooms(4).walls("Wood").floor("Linoleum").pool("Frame")
                .build();
        House house2 = new House.HouseBuilder().rooms(5).walls("Brick").floor("Parquet").garden("15 m^2")
                .build();
        System.out.println("House #1\n" + house1);
        System.out.println("House #2\n" + house2);
    }
}

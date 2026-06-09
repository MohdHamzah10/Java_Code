interface Bike {
    void offer();
    default void details() {
        System.out.println("This is a bike.");
    }
}

interface Scooty {
    void offer();
    default void details() {
        System.out.println("This is a scooty.");
    }
}

class BuySomething implements Bike, Scooty {
    @Override
    public void offer() {
        System.out.println("Offer available for bikes and scooties.");
    }

    @Override
    public void details() {
        Bike.super.details(); // Call the details() method from the Bike interface
        Scooty.super.details(); // Call the details() method from the Scooty interface
    }
}

public class w12q3 {
    public static void main(String[] args) {
        BuySomething item = new BuySomething();

        item.offer();
        item.details();
    }
}

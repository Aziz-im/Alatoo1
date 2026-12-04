package Lesson7;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

abstract class Courier {
    private String id;

    public Courier(String id) {
        this.id = id;
    }

    public String getCourierId() {
        return id;
    }

    public abstract double calculateFee(double km);

    public String describe() {
        return getClass().getSimpleName() + " #" + id;
    }
}

class BikeCourier extends Courier {
    public static final double MAX = 10;

    public BikeCourier(String id) {
        super(id);
    }

    @Override
    public double calculateFee(double km) {
        if (km > MAX) {
            throw new IllegalArgumentException("Bike courier: distance too long");
        }
        return 100 + 15 * km;
    }
}

class CarCourier extends Courier {
    private boolean fridge;

    public CarCourier(String id, boolean fridge) {
        super(id);
        this.fridge = fridge;
    }

    @Override
    public double calculateFee(double km) {
        double fee = 200 + 25 * km;
        if (fridge) {
            fee += 150;
        }
        return fee;
    }
}

class ElectricCarCourier extends CarCourier {
    private int battery;

    public ElectricCarCourier(String id, boolean fridge, int battery) {
        super(id, fridge);
        this.battery = battery;
    }

    @Override
    public double calculateFee(double km) {
        return super.calculateFee(km) * 0.9;
    }

    @Override
    public String describe() {
        return super.describe() + " (battery " + battery + " kWh, eco -10%)";
    }
}

class DroneCourier extends Courier {
    private double range;

    public DroneCourier(String id, double range) {
        super(id);
        this.range = range;
    }

    @Override
    public double calculateFee(double km) {
        if (km > range) {
            throw new IllegalArgumentException("Drone courier: out of range");
        }
        return 300 + 40 * km;
    }
}

abstract class BrokenCourier extends Courier {
    public BrokenCourier(String id) {
        super(id);
    }
}

public class intro1 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        List<Courier> fleet = new ArrayList<>();
        fleet.add(new BikeCourier("B-1"));
        fleet.add(new CarCourier("C-1", true));
        fleet.add(new ElectricCarCourier("E-1", false, 60));
        fleet.add(new DroneCourier("D-1", 8));

        int[] orders = {5, 12, 3};

        System.out.println("=== Part C ===");
        for (Courier c : fleet) {
            for (int km : orders) {
                try {
                    double fee = c.calculateFee(km);
                    System.out.printf("%s %d km -> %.2f%n", c.getCourierId(), km, fee);
                } catch (IllegalArgumentException e) {
                    System.out.printf("%s %d km -> rejected: %s%n", c.getCourierId(), km, e.getMessage());
                }
            }
        }

        System.out.println();
        System.out.println("=== Part D ===");

        try {
            Courier.class.getDeclaredConstructor(String.class).newInstance("X-1");
        } catch (Exception e) {
            System.out.println("new Courier(\"X-1\") -> " + e.getClass().getName());
        }

        try {
            BrokenCourier.class.getDeclaredConstructor(String.class).newInstance("BR-1");
        } catch (Exception e) {
            System.out.println("new BrokenCourier(\"BR-1\") -> " + e.getClass().getName());
        }

        Courier bike = fleet.get(0);
        try {
            Object x = Courier.class.getDeclaredField("id").get(bike);
            System.out.println("bike.id = " + x);
        } catch (Exception e) {
            System.out.println("bike.id -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        System.out.println("bike.getCourierId() -> " + bike.getCourierId());

        System.out.println();
        System.out.println("=== Bonus ===");
        for (Courier c : fleet) {
            System.out.println(c.describe());
        }
    }
}
import java.util.*;

public class ParkingLotSystem {

    String[] spots;
    int size = 500;

    public ParkingLotSystem() {
        spots = new String[size];
    }

    int hash(String plate) {
        return Math.abs(plate.hashCode()) % size;
    }

    public int parkVehicle(String plate) {

        int index = hash(plate);

        while (spots[index] != null) {
            index = (index + 1) % size;
        }

        spots[index] = plate;
        return index;
    }

    public void exitVehicle(String plate) {

        for (int i = 0; i < size; i++) {
            if (plate.equals(spots[i])) {
                spots[i] = null;
                System.out.println("Vehicle exited from spot " + i);
            }
        }
    }

    public static void main(String[] args) {

        ParkingLotSystem lot = new ParkingLotSystem();

        System.out.println(lot.parkVehicle("ABC123"));
        System.out.println(lot.parkVehicle("XYZ999"));

        lot.exitVehicle("ABC123");
    }
}
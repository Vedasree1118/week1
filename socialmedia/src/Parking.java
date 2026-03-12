class ParkingLot {

    static class Spot {
        String plate;
        boolean occupied;
    }

    Spot[] table;
    int size;

    ParkingLot(int capacity) {
        table = new Spot[capacity];
        size = capacity;

        for (int i = 0; i < capacity; i++)
            table[i] = new Spot();
    }

    int hash(String plate) {
        return Math.abs(plate.hashCode()) % size;
    }

    int parkVehicle(String plate) {

        int index = hash(plate);

        int probes = 0;

        while (table[index].occupied) {
            index = (index + 1) % size;
            probes++;
        }

        table[index].plate = plate;
        table[index].occupied = true;

        return index;
    }

    void exitVehicle(String plate) {

        int index = hash(plate);

        while (table[index].occupied) {

            if (table[index].plate.equals(plate)) {
                table[index].occupied = false;
                return;
            }

            index = (index + 1) % size;
        }
    }
}

public class LinearProbingParking {
    private String[] lot;
    private int size;

    public LinearProbingParking(int size) {
        this.size = size;
        this.lot = new String[size];
    }

    public void park(String plate) {
        int hash = Math.abs(plate.hashCode()) % size;
        int i = hash;

        // Linear probing
        while (lot[i] != null) {
            i = (i + 1) % size;
            if (i == hash) {
                System.out.println("Lot is full!");
                return;
            }
        }
        lot[i] = plate;
        System.out.println("Vehicle " + plate + " parked at spot: " + i);
    }

    public static void main(String[] args) {
        LinearProbingParking p = new LinearProbingParking(5);
        p.park("CAR-1");
        p.park("CAR-2"); // Simulate collision if hashes match
        p.park("CAR-3");
    }
}
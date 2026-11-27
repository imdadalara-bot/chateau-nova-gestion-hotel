public class ChambresEnMaintenance {

    public static double applyDiscount(double rate, double percentage) {
        return rate - (rate * percentage / 100);
    }

    public static void main(String[] args) {
        String[] roomTypes = {"Standard", "Suite", "Family"};
        double[] rates = {80.0, 150.0, 200.0};

        for (int i = 0; i < roomTypes.length; i++) {
            double rate = rates[i];
            double discountedRate = applyDiscount(rate, 10.0);

            if (discountedRate < 0) {
                System.out.println("Tarif invalide pour " + roomTypes[i]);
            } else {
                switch (roomTypes[i]) {
                    case "Suite":
                        System.out.println(roomTypes[i] + " (haut de gamme) : "
                                + discountedRate + "€");
                        break;
                    default:
                        System.out.println(roomTypes[i] + " : " + discountedRate + "€");
                }
            }
        }
    }
}


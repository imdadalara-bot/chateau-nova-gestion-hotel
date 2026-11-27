public class JuniorSuite extends Chambre {
    private boolean hasBalcony;

    public JuniorSuite(int numero, double rate, boolean hasBalcony) {
        super(numero, "Junior Suite", rate);
        this.hasBalcony = hasBalcony;
    }


    @Override
    public double calculateRate() {
        double total = getRate();
        if (hasBalcony) {
            total = total + 20.0;
        }
        return total;
    }
}


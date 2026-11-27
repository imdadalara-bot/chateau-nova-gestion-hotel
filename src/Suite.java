public class Suite extends Chambre {
    private boolean hasJacuzzi;

    public Suite(int numero, double rate, boolean hasJacuzzi) {
        super(numero, "Suite", rate);
        this.hasJacuzzi = hasJacuzzi;
    }

    @Override
    public double calculateRate() {
        double total = getRate();
        if (hasJacuzzi) {
            total = total + 50.0;
        }
        return total;
    }
}
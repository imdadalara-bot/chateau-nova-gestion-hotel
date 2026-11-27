public class Standard extends Chambre {

    public Standard(int numero, double rate) {
        super(numero, "Standard", rate);
    }

    @Override
    public double calculateRate() {
        return getRate();
    }
}
public class OptionParking extends OptionDecorator {

    public OptionParking(StrategieTarif wrapped) {
        super(wrapped);
    }

    @Override
    public double calculer(double tarif) {
        return wrapped.calculer(tarif) + 8.0; // délègue, puis ajoute son supplément
    }
}

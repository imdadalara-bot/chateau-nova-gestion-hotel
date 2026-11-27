public class OptionSpa extends OptionDecorator {

    public OptionSpa(StrategieTarif wrapped) {
        super(wrapped);
    }

    @Override
    public double calculer(double tarif) {
        return wrapped.calculer(tarif) + 30.0; // délègue, puis ajoute son supplément
    }
}
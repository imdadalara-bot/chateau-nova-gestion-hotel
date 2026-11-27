public class OptionPetitDejeuner extends OptionDecorator {

    public OptionPetitDejeuner(StrategieTarif wrapped) {
        super(wrapped);
    }

    @Override
    public double calculer(double tarif) {
        return wrapped.calculer(tarif) + 12.0; // délègue, puis ajoute son supplément
    }
}

public class TarifPromotion implements StrategieTarif {

    @Override
    public double calculer(double tarif) {
        return tarif * 0.85; // -15 % pendant une promotion
    }
}
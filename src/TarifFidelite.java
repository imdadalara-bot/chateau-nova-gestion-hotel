public class TarifFidelite implements StrategieTarif {

    @Override
    public double calculer(double tarif) {
        return tarif * 0.90; // -10 % pour un client fidèle
    }
}
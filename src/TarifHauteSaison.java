public class TarifHauteSaison implements StrategieTarif {

    @Override
    public double calculer(double tarif) {
        return tarif * 1.20; // +20 % en haute saison
    }
}
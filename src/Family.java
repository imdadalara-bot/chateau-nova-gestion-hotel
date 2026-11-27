public class Family extends Chambre {
    private int beds; // caractéristique propre à la Familiale

    public Family(int numero, double rate, int beds) {
        super(numero, "Family", rate);
        this.beds = beds;
    }

    @Override
    public double calculateRate() {
        return getRate() + beds * 15.0; // chaque lit influence le prix
    }
}
public class Chambre {
    private int numero;
    private String type;
    private double rate;

    public Chambre(int numero, String type, double rate) {
        this.numero = numero;
        this.type = type;
        setRate(rate);
    }

    public int getNumero() {
        return numero;
    }

    public String getType() {
        return type;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        if (rate < 0) {
            System.out.println("Tarif refusé (" + rate + ") : il ne peut pas être négatif");
            return;
        }
        this.rate = rate;
    }

    public double calculateRate() {
        return rate;
    }

    public void display() {
        System.out.println("Chambre " + numero + " (" + type + ") : " + calculateRate() + " €");
    }
}
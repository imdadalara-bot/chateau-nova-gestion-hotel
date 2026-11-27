public class PaiementMobileMoney implements ModePaiement {

    @Override
    public void pay(double amount) {
        System.out.println("Paiement de " + amount + " € par Mobile Money");
    }
}
public class ComptabiliteObserver implements ReservationObserver {

    @Override
    public void onStatusChanged(Reservation reservation) {
        System.out.println("Comptabilité : réservation " + reservation.getId()
                + " -> " + reservation.getStatus()
                + ", montant " + reservation.getTotal() + " €");
    }
}
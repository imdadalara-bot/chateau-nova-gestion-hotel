public class MenageObserver implements ReservationObserver {
    @Override
    public void onStatusChanged(Reservation reservation) {
        System.out.println("Ménage : chambre " + reservation.getChambre().getNumero()
                + " -> " + reservation.getStatus());
    }
}
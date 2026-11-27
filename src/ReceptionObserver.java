public class ReceptionObserver implements ReservationObserver {

    @Override
    public void onStatusChanged(Reservation reservation) {
        System.out.println("Réception : réservation " + reservation.getId()
                + " -> " + reservation.getStatus());
    }
}

public class ClientObserver implements ReservationObserver {

    @Override
    public void onStatusChanged(Reservation reservation) {
        System.out.println("Client " + reservation.getClient().getName()
                + " informé : votre réservation est " + reservation.getStatus());
    }
}
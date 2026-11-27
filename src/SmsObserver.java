public class SmsObserver implements ReservationObserver {

    @Override
    public void onStatusChanged(Reservation reservation) {
        System.out.println("SMS envoyé au " + reservation.getClient().getPhone()
                + " : réservation " + reservation.getStatus());
    }
}
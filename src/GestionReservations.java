import java.util.ArrayList;

public class GestionReservations {
    private ArrayList<Reservation> reservations = new ArrayList<>();


    public synchronized void addReservation(Reservation nouvelle) {
        if (nouvelle.getNuits() <= 0) {
            throw new IllegalArgumentException("Nombre de nuits invalide");
        }
        for (Reservation existante : reservations) {
            boolean memeChambre = existante.getChambre().getNumero()
                    == nouvelle.getChambre().getNumero();
            boolean chevauche = nouvelle.getDate().isBefore(existante.getDateFin())
                    && existante.getDate().isBefore(nouvelle.getDateFin());
            if (memeChambre && chevauche) {
                throw new ChambreDejaReserveeException("Chambre "
                        + nouvelle.getChambre().getNumero() + " déjà réservée du "
                        + existante.getDate() + " au " + existante.getDateFin());
            }
        }
        reservations.add(nouvelle);
    }

    public synchronized int size() {
        return reservations.size();
    }

    public synchronized ArrayList<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }
}
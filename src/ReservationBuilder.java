import java.time.LocalDate;

public class ReservationBuilder {
    private int id;
    private Chambre chambre;
    private Client client;
    private int nuits = 1;
    private LocalDate date = LocalDate.now();
    private StrategieTarif strategie = new TarifNormal();

    public ReservationBuilder id(int id) {
        this.id = id;
        return this;
    }

    public ReservationBuilder chambre(Chambre chambre) {
        this.chambre = chambre;
        return this;
    }

    public ReservationBuilder client(Client client) {
        this.client = client;
        return this;
    }

    public ReservationBuilder nuits(int nuits) {
        this.nuits = nuits;
        return this;
    }

    public ReservationBuilder date(LocalDate date) {
        this.date = date;
        return this;
    }

    public ReservationBuilder strategie(StrategieTarif strategie) {
        this.strategie = strategie;
        return this;
    }

    public Reservation build() {
        Reservation reservation = new Reservation(id, chambre, client, nuits, date);
        reservation.setStrategie(strategie);
        return reservation;
    }
}
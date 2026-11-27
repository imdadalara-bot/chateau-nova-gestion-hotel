import java.time.LocalDate;
import java.util.ArrayList;

public class Reservation {
    private int id;
    private Chambre chambre;
    private Client client;
    private int nuits;
    private LocalDate date; // date de la réservation
    private StrategieTarif strategie = new TarifNormal(); // façon de calculer le tarif
    private String status = "En attente";
    private ArrayList<ReservationObserver> observers = new ArrayList<>();

    public Reservation(int id, Chambre chambre, Client client, int nuits, LocalDate date) {
        this.id = id;
        this.chambre = chambre;
        this.client = client;
        this.nuits = nuits;
        this.date = date;
    }

    // Anciens constructeurs conservés : la date vaut alors celle d'aujourd'hui
    public Reservation(int id, Chambre chambre, Client client, int nuits) {
        this(id, chambre, client, nuits, LocalDate.now());
    }

    public Reservation(Chambre chambre, Client client, int nuits) {
        this(0, chambre, client, nuits);
    }

    public Reservation(Chambre chambre, Client client) {
        this(chambre, client, 1);
    }

    public Client getClient() {
        return client;
    }

    public String getStatus() {
        return status;
    }

    public void addObserver(ReservationObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(ReservationObserver observer) {
        observers.remove(observer); // désabonnement
    }

    public void setStatus(String status) {
        this.status = status;
        for (ReservationObserver observer : observers) {
            observer.onStatusChanged(this); // Reservation ignore qui écoute
        }
    }

    public int getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public Chambre getChambre() {
        return chambre;
    }

    public int getNuits() {
        return nuits;
    }

    public LocalDate getDateFin() {
        return date.plusDays(nuits); // jour du départ
    }

    public void setStrategie(StrategieTarif strategie) {
        this.strategie = strategie;
    }

    public double getTotal() {
        return strategie.calculer(chambre.calculateRate()) * nuits;
    }

    public void display() {
        System.out.println(client.getName() + " a réservé la chambre " + chambre.getNumero()
                + " au tarif de " + chambre.calculateRate() + " €");
    }

    public void displayDetails() {
        System.out.println("Réservation " + id + " - " + date + " - " + client.getName()
                + " - chambre " + chambre.getNumero() + " - total " + getTotal() + " €");
    }

    public void confirm(ModePaiement paiement, CanalNotification canal) {
        paiement.pay(getTotal());
        canal.send(client, "Réservation confirmée, chambre " + chambre.getNumero()
                + ", total " + getTotal() + " €");
    }
}
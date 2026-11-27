import java.time.LocalDate;
import java.util.ArrayList;
public class Hotel {
    private String nom;
    private ArrayList<Chambre> chambres = new ArrayList<>();
    // registre propre à l'hôtel
    private GestionReservations gestion = new GestionReservations();
    private int prochainId = 1;
    public Hotel(String nom) {
        this.nom = nom;
    }
    public String getNom() {
        return nom;
    }
    // le numéro de chambre doit être unique dans CET hôtel (pas entre hôtels)
    public synchronized void ajouterChambre(Chambre chambre) {
        for (Chambre existante : chambres) {
            if (existante.getNumero() == chambre.getNumero()) {
                throw new IllegalArgumentException("Chambre " + chambre.getNumero()
                        + " existe déjà à " + nom);
            }
        }
        chambres.add(chambre);
    }
    public synchronized Chambre trouverChambre(int numero) {
        for (Chambre chambre : chambres) {
            if (chambre.getNumero() == numero) {
                return chambre;
            }
        }
        throw new IllegalArgumentException("Chambre " + numero + " inconnue à " + nom);
    }
    private synchronized int nouvelId() {
        return prochainId++;
    }
    // pas synchronized : chaque étape prend UN seul verrou à la fois, puis le rend aussitôt
// (pas d'interblocage possible). La section critique reste dans addReservation.
    public Reservation reserver(int numeroChambre, Client client, int nuits, LocalDate date) {
        Chambre chambre = trouverChambre(numeroChambre); // verrou de l'hôtel, rendu aussitôt
        int id = nouvelId(); // verrou de l'hôtel, rendu aussitôt
        Reservation reservation = new Reservation(id, chambre, client, nuits, date);
        gestion.addReservation(reservation); // verrou du registre de CET hôtel
        return reservation;
    }
    public int nombreReservations() {
        return gestion.size();
    }
    public ArrayList<Reservation> getReservations() {
        return gestion.getReservations();
    }
}

import java.time.LocalDate;
import java.util.ArrayList;
public class ReceptionnistesMultiHotelsDemo {
    // à copier dans ton Main : seance14()
    public static void seance14() throws InterruptedException {
        GroupeHotelier groupe = new GroupeHotelier();
        String[] noms = {"Cotonou", "Ouidah", "Grand-Popo"};
        for (String nom : noms) {
            Hotel hotel = new Hotel(nom);
            hotel.ajouterChambre(new Standard(101, 80.0)); // une 101 dans chaque hôtel
            groupe.ajouterHotel(hotel);
        }
        Client client = new Client("Imdad", "imdad@mail.com", "0100000000");
        LocalDate date = LocalDate.of(2026, 12, 25); // même date pour tout le monde
// 5 réceptionnistes par hôtel, tous en même temps, tous sur la chambre 101
        ArrayList<Thread> receptionnistes = new ArrayList<>();
        for (String nom : noms) {
            Hotel hotel = groupe.getHotel(nom);
            for (int i = 0; i < 5; i++) {
                Thread t = new Thread(() -> {
                    try {
                        hotel.reserver(101, client, 1, date);
                    } catch (ChambreDejaReserveeException e) {
// refus normal : la 101 de CET hôtel est déjà prise
                    }
                });
                receptionnistes.add(t);
                t.start();
            }
        }
        for (Thread t : receptionnistes) {
            t.join();
        }
        for (String nom : noms) {
            System.out.println(nom + " : " + groupe.getHotel(nom).nombreReservations()
                    + " réservation(s) pour la chambre 101 (attendu : 1)");
        }
    }
    public static void main(String[] args) throws InterruptedException {
        seance14();
    }
}

// Programme de test fourni en séance 13 : il simule plusieurs réceptionnistes qui valident, au
// même instant, la réservation de la même chambre pour la même date.
//
// Le fichier est autonome : il se lance tel quel, sans votre projet (java ReceptionistSimulation.java).
// Il contient une copie réduite du modèle de réservation de la séance 11 (Room, Customer,
// Reservation, RoomAlreadyBookedException, ReservationBook), limitée à ce dont la simulation a
// besoin. Le bookRoom(...) de ReservationBook est celui de la séance 7, sans modification.
//
// La simulation rejoue le week-end de Noël (vendredi 25, samedi 26 et dimanche 27 décembre 2026),
// dans un seul registre de réservations. Les 10 réceptionnistes de l'hôtel traitent tous en même
// temps les demandes des clients : chacun en reçoit 300, chacune pour une chambre (de 101 à 110) et
// un jour du week-end tirés au hasard. Une chambre ne peut être réservée qu'une fois par jour :
// toute demande pour une chambre déjà prise ce jour-là devrait être refusée par
// RoomAlreadyBookedException. À la fin du week-end, le programme liste les chambres réservées
// plusieurs fois le même jour, avec les réservations concernées et les réceptionnistes qui les ont
// validées.
//
// Le bug dépend du hasard : d'un lancement à l'autre, le nombre de doubles réservations change, et
// il peut arriver qu'un lancement n'en montre aucune. Relancez plusieurs fois avant de conclure.
//
// Votre zone de travail est ReservationBook : c'est là que vous corrigez le bug, puis vous
// reportez la correction dans le ReservationBook de votre projet. Le main n'est pas à modifier.

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

public class ReceptionistSimulation {

    // --- Copie réduite du modèle de la séance 11 -------------------------------------------

    public static class Room {
        private int number;

        public Room(int number) {
            this.number = number;
        }

        public int getNumber() {
            return number;
        }
    }

    public static class Customer {
        private String name;
        private String email;

        public Customer(String name, String email) {
            this.name = name;
            this.email = email;
        }

        public String getName() {
            return name;
        }

        public String getEmail() {
            return email;
        }
    }

    public static class Reservation {
        private long id;
        private Room room;
        private Customer customer;
        private String date; // format ISO "AAAA-MM-JJ"

        public Reservation(long id, Room room, Customer customer, String date) {
            this.id = id;
            this.room = room;
            this.customer = customer;
            this.date = date;
        }

        public long getId() {
            return id;
        }

        public Room getRoom() {
            return room;
        }

        public Customer getCustomer() {
            return customer;
        }

        public String getDate() {
            return date;
        }
    }

    public static class RoomAlreadyBookedException extends RuntimeException {
        public RoomAlreadyBookedException(String message) {
            super(message);
        }
    }

    // --- Zone de travail ---------------------------------------------------------------------

    public static class ReservationBook {
        private HashMap<Long, Reservation> reservationsById = new HashMap<>();

        // une double réservation (même chambre, même date) est refusée
        public synchronized void bookRoom(Reservation reservation) {
            for (Reservation existing : reservationsById.values()) {
                if (existing.getRoom().getNumber() == reservation.getRoom().getNumber()
                        && existing.getDate().equals(reservation.getDate())) {
                    throw new RoomAlreadyBookedException("Chambre " + reservation.getRoom().getNumber()
                            + " déjà réservée le " + reservation.getDate());
                }
            }
            reservationsById.put(reservation.getId(), reservation);
        }

        public synchronized Reservation findById(long id) {
            return reservationsById.get(id);
        }

        public synchronized int size() {
            return reservationsById.size();
        }
    }

    // --- Simulation (à ne pas modifier) ------------------------------------------------------

    private static final int RECEPTIONISTS = 10; // réceptionnistes qui travaillent en même temps
    private static final int REQUESTS = 300; // demandes reçues par chaque réceptionniste
    private static final int FIRST_ROOM = 101;
    private static final int ROOMS = 10; // chambres 101 à 110
    private static final String[] DAYS = {"2026-12-25", "2026-12-26", "2026-12-27"}; // le week-end de Noël
    private static final int SLOTS_SHOWN = 5; // chambres réservées plusieurs fois détaillées dans le bilan

    // une réservation que le système a validée, et le réceptionniste qui l'a saisie
    private static class Confirmation {
        private int receptionist;
        private Reservation reservation;

        private Confirmation(int receptionist, Reservation reservation) {
            this.receptionist = receptionist;
            this.reservation = reservation;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ReservationBook book = new ReservationBook(); // un seul registre pour tout le week-end
        Room[] rooms = new Room[ROOMS];
        for (int i = 0; i < ROOMS; i++) {
            rooms[i] = new Room(FIRST_ROOM + i);
        }

        // un carnet par réceptionniste : chacun n'écrit que dans le sien, aucun conflit possible
        List<List<Confirmation>> confirmations = new ArrayList<>();
        int[] unexpectedErrors = new int[RECEPTIONISTS];
        String[] lastUnexpectedError = new String[RECEPTIONISTS];

        // on prépare un carnet de confirmations vide pour chaque réceptionniste
        for (int i = 0; i < RECEPTIONISTS; i++) {
            confirmations.add(new ArrayList<>());
        }

        Thread[] receptionists = new Thread[RECEPTIONISTS]; // un par réceptionniste : chacun travaillera de son côté

        for (int i = 0; i < RECEPTIONISTS; i++) {
            int number = i + 1; // réceptionniste n°1 à n°10
            List<Confirmation> notebook = confirmations.get(i);
            long firstId = (long) i * REQUESTS + 1; // numéros de réservation propres à ce réceptionniste
            // chaque réceptionniste traite ses demandes l'une après l'autre
            receptionists[i] = new Thread(() -> {
                Random random = new Random();
                for (int request = 0; request < REQUESTS; request++) {
                    long id = firstId + request;
                    Room room = rooms[random.nextInt(ROOMS)];
                    String day = DAYS[random.nextInt(DAYS.length)];
                    Reservation reservation = new Reservation(id, room,
                            new Customer("Client " + id, "client" + id + "@example.com"), day);
                    try {
                        book.bookRoom(reservation);
                        notebook.add(new Confirmation(number, reservation)); // aucun refus : la réservation est validée
                    } catch (RoomAlreadyBookedException e) {
                        // refus attendu : la chambre est déjà prise ce jour-là
                    } catch (RuntimeException e) {
                        unexpectedErrors[number - 1]++; // erreur inattendue, notée pour le bilan
                        lastUnexpectedError[number - 1] = e.getClass().getSimpleName();
                    }
                }
            });
        }

        for (Thread receptionist : receptionists) {
            receptionist.start(); // ce réceptionniste se met au travail ; on appelle déjà le suivant, sans attendre qu'il ait fini
        }
        // on ne fait le bilan qu'une fois que tous les réceptionnistes ont fini
        for (Thread receptionist : receptionists) {
            receptionist.join(); // on attend que ce réceptionniste ait fini ; s'il a déjà fini, on passe aussitôt au suivant
        }

        report(book, confirmations, unexpectedErrors, lastUnexpectedError);
    }

    // bilan du week-end : regroupe les réservations validées par chambre et par jour, puis liste
    // les chambres réservées plusieurs fois le même jour
    private static void report(ReservationBook book, List<List<Confirmation>> confirmations,
                               int[] unexpectedErrors, String[] lastUnexpectedError) {
        Map<String, List<Confirmation>> bySlot = new TreeMap<>(); // trié par jour, puis par chambre
        int validated = 0;
        int lost = 0;
        for (List<Confirmation> notebook : confirmations) {
            for (Confirmation confirmation : notebook) {
                Reservation reservation = confirmation.reservation;
                String slot = reservation.getDate() + " chambre " + reservation.getRoom().getNumber();
                bySlot.computeIfAbsent(slot, key -> new ArrayList<>()).add(confirmation);
                validated++;
                if (book.findById(reservation.getId()) == null) {
                    lost++;
                }
            }
        }

        List<String> doubleBooked = new ArrayList<>();
        for (Map.Entry<String, List<Confirmation>> entry : bySlot.entrySet()) {
            List<Confirmation> sameSlot = entry.getValue();
            if (sameSlot.size() > 1) {
                Reservation first = sameSlot.get(0).reservation;
                StringBuilder text = new StringBuilder();
                text.append("  - chambre ").append(first.getRoom().getNumber()).append(" le ").append(first.getDate())
                        .append(" : ").append(sameSlot.size()).append(" réservations validées\n");
                for (Confirmation confirmation : sameSlot) {
                    text.append("      réservation n°").append(confirmation.reservation.getId())
                            .append(" (").append(confirmation.reservation.getCustomer().getName()).append(")")
                            .append(", validée par le réceptionniste n°").append(confirmation.receptionist).append("\n");
                }
                doubleBooked.add(text.toString());
            }
        }

        System.out.println("Week-end simulé : du " + DAYS[0] + " au " + DAYS[DAYS.length - 1] + ", " + RECEPTIONISTS
                + " réceptionnistes, " + ROOMS + " chambres (" + FIRST_ROOM + " à " + (FIRST_ROOM + ROOMS - 1) + ")");
        System.out.println("Demandes traitées : " + RECEPTIONISTS * REQUESTS
                + " ; réservations validées : " + validated);
        System.out.println("Attendu : au plus une réservation par chambre et par jour, soit " + ROOMS * DAYS.length + " au maximum");
        if (doubleBooked.isEmpty()) {
            System.out.println("Aucune chambre réservée deux fois le même jour sur ce lancement");
        } else {
            System.out.println("Chambres réservées plusieurs fois le même jour : " + doubleBooked.size());
            for (int i = 0; i < Math.min(SLOTS_SHOWN, doubleBooked.size()); i++) {
                System.out.print(doubleBooked.get(i));
            }
            if (doubleBooked.size() > SLOTS_SHOWN) {
                System.out.println("  ... et " + (doubleBooked.size() - SLOTS_SHOWN) + " autre(s)");
            }
        }
        if (lost > 0) {
            // le registre lui-même a été abîmé par le travail simultané des réceptionnistes
            System.out.println("Réservations validées mais introuvables dans le registre : " + lost);
        }
        int errors = 0;
        String last = "";
        for (int i = 0; i < RECEPTIONISTS; i++) {
            errors += unexpectedErrors[i];
            if (lastUnexpectedError[i] != null) {
                last = lastUnexpectedError[i];
            }
        }
        System.out.println("Demandes interrompues par une erreur inattendue : " + errors
                + (errors > 0 ? " (dernière : " + last + ")" : ""));
    }
}
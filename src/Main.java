import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
public class Main {

    public static void seance1() {
        ChambresEnMaintenance.main(new String[0]);
        ChambresEnMaintenance.main(new String[0]);
    }

    public static void seance2() {
        Chambre C1 = new Standard(101, 80.0);
        Chambre C2 = new Suite(201, 150.0, false);
        Chambre C3 = new Family(301, 200.0, 0);
        C1.display();
        C2.display();
        C3.display();
        C1.setRate(-50.0);                     // refusé par le setter
        Chambre C4 = new Standard(102, -20.0); // refusé par le constructeur
        C1.display();
        C4.display();
        Client client = new Client("Imdad", "imdad@mail.com", "+22901000000");
        Reservation reservation = new Reservation(C2, client);
        reservation.display();
    }
    // Séance 3 : liste polymorphe
    public static void seance3() {
        ArrayList<Chambre> chambres = new ArrayList<>();
        chambres.add(new Standard(101, 80.0));
        chambres.add(new Suite(201, 150.0, true));
        chambres.add(new Family(301, 100.0, 4));
        for (Chambre chambre : chambres) {
            chambre.display();
        }
    }
    // Séance 4 : Junior Suite, paiements et notifications
    public static void seance4() {
        ArrayList<Chambre> chambres = new ArrayList<>();
        chambres.add(new Standard(101, 80.0));
        chambres.add(new JuniorSuite(151, 110.0, true));
        chambres.add(new Suite(201, 150.0, true));
        chambres.add(new Family(301, 100.0, 4));
        Client client = new Client("Imdad", "imdad@mail.com", "+22901000000");
        Reservation r1 = new Reservation(chambres.get(0), client, 2);
        r1.confirm(new PaiementCarte(), new NotificationEmail());
        Reservation r2 = new Reservation(chambres.get(2), client, 3);
        r2.confirm(new PaiementEspeces(), new NotificationSms());
        Reservation r3 = new Reservation(chambres.get(1), client, 1);
        r3.confirm(new PaiementMobileMoney(), new NotificationSms());
    }
    // Recherche "à la main" dans une liste : on parcourt les éléments un par un
    public static Reservation chercherDansListe(ArrayList<Reservation> liste, int id) {
        for (Reservation reservation : liste) {
            if (reservation.getId() == id) {
                return reservation;
            }
        }
        return null;
    }
    // Séance 5 : Set (pas de doublons) et Map (accès rapide par identifiant)
    public static void seance5() {
        HashSet<Client> clients = new HashSet<>();
        Client c1 = new Client("Imdad", "imdad@mail.com", "+22901000000");
        Client c2 = new Client("Imdad", "imdad@mail.com", "+22901000000"); // mêmes informations
        System.out.println("Ajout de c1 : " + clients.add(c1));
        System.out.println("Ajout de c2 : " + clients.add(c2));
        System.out.println("Nombre de clients : " + clients.size());
        Chambre chambre = new Standard(101, 80.0);
        HashMap<Integer, Reservation> reservationsParId = new HashMap<>();
        reservationsParId.put(1, new Reservation(1, chambre, c1, 2));
        reservationsParId.put(2, new Reservation(2, chambre, c1, 3));
        Reservation trouvee = reservationsParId.get(2); // accès direct, sans boucle
        trouvee.display();
        System.out.println("La réservation 99 existe ? " + reservationsParId.containsKey(99));
        int[] tailles = {1000, 10000, 100000};
        for (int taille : tailles) {
            ArrayList<Reservation> liste = new ArrayList<>();
            HashMap<Integer, Reservation> map = new HashMap<>();
            for (int i = 1; i <= taille; i++) {
                Reservation reservation = new Reservation(i, chambre, c1, 1);
                liste.add(reservation);
                map.put(i, reservation);
            }
            int idCherche = taille; // la dernière : le pire cas pour la liste
            long debut = System.nanoTime();
            for (int essai = 0; essai < 1000; essai++) {
                chercherDansListe(liste, idCherche);
            }
            long tempsListe = (System.nanoTime() - debut) / 1000;
            debut = System.nanoTime();
            for (int essai = 0; essai < 1000; essai++) {
                map.get(idCherche);
            }
            long tempsMap = (System.nanoTime() - debut) / 1000;
            System.out.println("Taille " + taille + " : ArrayList = " + tempsListe
                    + " µs, HashMap = " + tempsMap + " µs (1000 recherches)");
        }
    }
    // Séance 6 : tri avec Comparator et grille de tarifs immuable
    public static void seance6() {
        Map<String, Double> grille = Map.of("Standard", 80.0, "Suite", 150.0, "Family", 200.0);
        System.out.println("Tarif de base Suite : " + grille.get("Suite") + " €");
        try {
            grille.put("Suite", 10.0); // tentative de modification
        } catch (UnsupportedOperationException e) {
            System.out.println("Modification refusée : la grille est en lecture seule");
        }
        Client client = new Client("Imdad", "imdad@mail.com", "+22901000000");
        Chambre standard = new Standard(101, grille.get("Standard"));
        Chambre suite = new Suite(201, grille.get("Suite"), true);
        Chambre family = new Family(301, grille.get("Family"), 2);
        ArrayList<Reservation> reservations = new ArrayList<>();
        reservations.add(new Reservation(1, standard, client, 2, LocalDate.of(2026, 12, 5)));
        reservations.add(new Reservation(2, suite, client, 1, LocalDate.of(2026, 12, 1)));
        reservations.add(new Reservation(3, family, client, 3, LocalDate.of(2026, 12, 5)));
        reservations.add(new Reservation(4, standard, client, 1, LocalDate.of(2026, 12, 1)));
        reservations.sort(Comparator.comparing(Reservation::getDate)
                .thenComparing(Reservation::getTotal, Comparator.reverseOrder()));
        for (Reservation reservation : reservations) {
            reservation.displayDetails();
        }
    }
    public static void tenter(GestionReservations gestion, Reservation reservation) {
        try {
            gestion.addReservation(reservation);
            System.out.println("Réservation " + reservation.getId() + " enregistrée");
        } catch (ChambreDejaReserveeException e) {
            System.out.println("Conflit : " + e.getMessage() + ". Proposez une autre chambre.");
        } catch (IllegalArgumentException e) {
            System.out.println("Saisie à corriger : " + e.getMessage());
        } finally {
            System.out.println("Tentative terminée pour la réservation " + reservation.getId());
        }
    }
    // Séance 7 : exceptions (double réservation d'une chambre)
    public static void seance7() {
        Client client = new Client("Imdad", "imdad@mail.com", "+22901000000");
        Chambre suite = new Suite(201, 150.0, true);
        Chambre standard = new Standard(101, 80.0);
        GestionReservations gestion = new GestionReservations();
        // 1er au 3 décembre : libre
        tenter(gestion, new Reservation(1, suite, client, 2, LocalDate.of(2026, 12, 1)));
        // 2 au 4 décembre : chevauche la réservation 1 -> refusée
        tenter(gestion, new Reservation(2, suite, client, 2, LocalDate.of(2026, 12, 2)));
        // 3 au 4 décembre : commence le jour du départ de la précédente -> acceptée
        tenter(gestion, new Reservation(3, suite, client, 1, LocalDate.of(2026, 12, 3)));
        // nombre de nuits invalide
        tenter(gestion, new Reservation(4, standard, client, 0, LocalDate.of(2026, 12, 1)));
        System.out.println("Réservations enregistrées : " + gestion.size());
    }
    // Séance 8 : Strategy (tarif variable) et Factory (création des chambres)
    public static void seance8() {
        Client client = new Client("Imdad", "imdad@mail.com", "+22901000000");
        // Mission 2 : toutes les chambres sont créées au même endroit
        Chambre suite = ChambreFactory.creer("Suite", 201, 150.0);
        Chambre standard = ChambreFactory.creer("Standard", 101, 80.0);
        suite.display();
        standard.display();
        try {
            ChambreFactory.creer("Penthouse", 901, 500.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        Reservation reservation = new Reservation(1, suite, client, 2, LocalDate.of(2026, 12, 1));
        System.out.println("Tarif normal : " + reservation.getTotal() + " €");
        reservation.setStrategie(new TarifHauteSaison());
        System.out.println("Haute saison : " + reservation.getTotal() + " €");
        reservation.setStrategie(new TarifFidelite());
        System.out.println("Client fidèle : " + reservation.getTotal() + " €");
        reservation.setStrategie(new TarifPromotion());
        System.out.println("Promotion : " + reservation.getTotal() + " €");
        // Une nouvelle règle sans écrire de classe : une fonction (lambda)
        reservation.setStrategie(tarif -> tarif - 10.0);
        System.out.println("Règle -10 € par nuit : " + reservation.getTotal() + " €");
    }

    public static void seance9() {
        Client client = new Client("Imdad", "imdad@mail.com", "+22901000000");
        Chambre suite = ChambreFactory.creer("Suite", 201, 150.0);
        // Builder : chaque étape est nommée, seul build() vient en dernier
        Reservation simple = new ReservationBuilder()
                .id(1)
                .chambre(suite)
                .client(client)
                .nuits(3)
                .date(LocalDate.of(2026, 12, 1))
                .build();
        System.out.println("Sans option : " + simple.getTotal() + " €");
        // Decorator : on empile les options autour de la stratégie de tarif
        StrategieTarif avecPetitDej = new OptionPetitDejeuner(new TarifNormal());
        StrategieTarif avecPetitDejEtSpa = new OptionSpa(avecPetitDej);
        StrategieTarif fideleAvecSpa = new OptionSpa(new TarifFidelite());
        Reservation r2 = new ReservationBuilder().id(2).chambre(suite).client(client)
                .nuits(3).strategie(avecPetitDej).build();
        System.out.println("Avec petit-déjeuner : " + r2.getTotal() + " €");
        Reservation r3 = new ReservationBuilder().id(3).chambre(suite).client(client)
                .nuits(3).strategie(avecPetitDejEtSpa).build();
        System.out.println("Avec petit-déjeuner et spa : " + r3.getTotal() + " €");
        Reservation r4 = new ReservationBuilder().id(4).chambre(suite).client(client)
                .nuits(3).strategie(fideleAvecSpa).build();
        System.out.println("Client fidèle avec spa : " + r4.getTotal() + " €");
        StrategieTarif toutCompris = new OptionParking(new OptionSpa(new OptionPetitDejeuner(
                new TarifNormal())));
        Reservation r5 = new ReservationBuilder().id(5).chambre(suite).client(client)
                .nuits(3).strategie(toutCompris).build();
        System.out.println("Tout compris : " + r5.getTotal() + " €");
    }

    public static void seance10() {
        Client client = new Client("Imdad", "imdad@mail.com", "+22901000000");
        Chambre suite = new Suite(201, 150.0, true);
        Reservation reservation = new Reservation(1, suite, client, 2, LocalDate.of(2026, 12, 1));
        MenageObserver menage = new MenageObserver();
        reservation.addObserver(new ReceptionObserver());
        reservation.addObserver(menage);
        reservation.addObserver(new ClientObserver());
        reservation.setStatus("Validée");
        reservation.addObserver(new ComptabiliteObserver());
        reservation.addObserver(new SmsObserver());
        reservation.removeObserver(menage);
        reservation.setStatus("Annulée");
    }
    public static void main(String[] args) {
        System.out.println("=== Séance 1 ===");
        seance1();
        System.out.println("=== Séance 2 ===");
        seance2();
        System.out.println("=== Séance 3 ===");
        seance3();
        System.out.println("=== Séance 4 ===");
        seance4();
        System.out.println("=== Séance 5 ===");
        seance5();
        System.out.println("=== Séance 6 ===");
        seance6();
        System.out.println("=== Séance 7 ===");
        seance7();
        System.out.println("=== Séance 8 ===");
        seance8();
        System.out.println("=== Séance 9 ===");
        seance9();
        System.out.println("=== Séance 10 ===");
        seance10();
    }
}

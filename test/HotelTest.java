import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import static org.junit.jupiter.api.Assertions.*;
public class HotelTest {
    private GroupeHotelier groupe;
    private Hotel ouidah;
    private Hotel grandPopo;
    private Client client;
    private LocalDate date;
    @BeforeEach
    void preparer() {
        groupe = new GroupeHotelier();
        ouidah = new Hotel("Ouidah");
        grandPopo = new Hotel("Grand-Popo");
        ouidah.ajouterChambre(new Standard(101, 80.0));
        grandPopo.ajouterChambre(new Standard(101, 80.0));
        groupe.ajouterHotel(ouidah);
        groupe.ajouterHotel(grandPopo);
        client = new Client("Imdad", "imdad@mail.com", "0100000000");
        date = LocalDate.of(2026, 12, 25);
    }

    @Test
    void memeNumeroMemeDateDansDeuxHotelsEstAccepte() {
        ouidah.reserver(101, client, 2, date);
        assertDoesNotThrow(() -> grandPopo.reserver(101, client, 2, date));
        assertEquals(1, ouidah.nombreReservations());
        assertEquals(1, grandPopo.nombreReservations());
    }

    @Test
    void memeHotelMemeChambreMemeDateEstRefuse() {
        ouidah.reserver(101, client, 2, date);
        assertThrows(ChambreDejaReserveeException.class,
                () -> ouidah.reserver(101, client, 1, date));
        assertEquals(1, ouidah.nombreReservations());
    }
    @Test
    void numeroDeChambreEnDoubleDansUnMemeHotelEstRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> ouidah.ajouterChambre(new Standard(101, 90.0)));
    }
    @Test
    void chambreInconnueDansCetHotelEstRefusee() {
        assertThrows(IllegalArgumentException.class,
                () -> ouidah.reserver(999, client, 1, date));
    }
    @Test
    void hotelInconnuEstRefuse() {
        assertThrows(IllegalArgumentException.class, () -> groupe.getHotel("Parakou"));
    }
    @Test
    void hotelEnDoubleDansLeGroupeEstRefuse() {
        assertThrows(IllegalArgumentException.class,
                () -> groupe.ajouterHotel(new Hotel("Ouidah")));
    }
    @Test
    void receptionnistesSimultanesDansTroisHotels() throws InterruptedException {
        Hotel cotonou = new Hotel("Cotonou");
        cotonou.ajouterChambre(new Standard(101, 80.0));
        groupe.ajouterHotel(cotonou);
        Hotel[] hotels = {ouidah, grandPopo, cotonou};
        ExecutorService pool = Executors.newFixedThreadPool(8);
        for (int i = 0; i < 600; i++) {
            Hotel hotel = hotels[i % 3];
            pool.submit(() -> {
                try {
                    hotel.reserver(101, client, 1, date);
                } catch (ChambreDejaReserveeException e) {

                }
            });
        }
        pool.shutdown();
        pool.awaitTermination(10, TimeUnit.SECONDS);
        assertEquals(1, ouidah.nombreReservations());
        assertEquals(1, grandPopo.nombreReservations());
        assertEquals(1, cotonou.nombreReservations());
    }

    @Test
    void ouidahNAttendPasGrandPopo() throws InterruptedException {
        Thread ouidahReceptionniste = new Thread(() -> ouidah.reserver(101, client, 1, date));
        synchronized (grandPopo) {
            ouidahReceptionniste.start();
            ouidahReceptionniste.join(2000);
            assertFalse(ouidahReceptionniste.isAlive());
        }
        assertEquals(1, ouidah.nombreReservations());
    }
}
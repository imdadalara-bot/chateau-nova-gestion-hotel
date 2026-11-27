import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;
public class ReservationTest {
    private Client client;
    @BeforeEach
    void preparer() {
        client = new Client("Imdad", "imdad@mail.com", "0100000000");
    }

    @Test
    void standardTarifNormalFacturePrixDeBase() {
        Reservation r = new Reservation(1, new Standard(101, 80.0),
                client, 2, LocalDate.of(2026, 7, 1));
        assertEquals(160.0, r.getTotal(), 0.001);
    }

    @Test
    void suiteJacuzziHauteSaisonApplique20Pourcent() {
        Reservation r = new Reservation(2, new Suite(201, 150.0, true),
                client, 1, LocalDate.of(2026, 8, 1));
        r.setStrategie(new TarifHauteSaison());
        assertEquals(240.0, r.getTotal(), 0.001);
    }

    @Test
    void tarifNegatifRefuseALaCreation() {
        Chambre c = new Standard(102, -50.0);
        assertEquals(0.0, c.getRate(), 0.001);
    }

    @Test
    void changerLeModeDeTarifRecalculeLeTotal() {
        Reservation r = new Reservation(3, new Standard(103, 100.0),client, 1, LocalDate.of(2026, 9, 1));
        assertEquals(100.0, r.getTotal(), 0.001);
        r.setStrategie(new TarifFidelite());
        assertEquals(90.0, r.getTotal(), 0.001);
        r.setStrategie(new TarifPromotion());
        assertEquals(85.0, r.getTotal(), 0.001);
    }

    @Test
    void chambreGratuiteDonneTotalZero() {
        Reservation r = new Reservation(4, new Standard(104, 0.0),
                client, 3, LocalDate.of(2026, 9, 1));
        assertDoesNotThrow(() -> r.getTotal());
        assertEquals(0.0, r.getTotal(), 0.001);
    }
}
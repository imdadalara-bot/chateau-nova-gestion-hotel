import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;
public class GestionReservationsTest {
    private GestionReservations gestion;
    private Client client;
    private Chambre chambre;
    @BeforeEach
    void preparer() {
        gestion = new GestionReservations();
        client = new Client("Imdad", "imdad@mail.com", "0100000000");
        chambre = new Standard(101, 80.0);
        gestion.addReservation(
                new Reservation(1, chambre, client, 3, LocalDate.of(2026, 7, 10)));
    }
    // Cas 4 : même chambre, même date -> refusé
    @Test
    void memeChambreMemeDateEstRefusee() {
        Reservation doublon = new Reservation(2, chambre, client, 2, LocalDate.of(2026, 7, 10));
        assertThrows(ChambreDejaReserveeException.class, () -> gestion.addReservation(doublon));
    }
    // Cas 5 : même chambre, autre date -> acceptée
    @Test
    void memeChambreAutreDateEstAcceptee() {
        Reservation autre = new Reservation(3, chambre, client, 2, LocalDate.of(2026, 8, 1));
        assertDoesNotThrow(() -> gestion.addReservation(autre));
        assertEquals(2, gestion.size());
    }
}
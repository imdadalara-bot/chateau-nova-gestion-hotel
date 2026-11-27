import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class NonRegressionHotelTest {
    private Hotel ouidah;
    private Client client;
    private LocalDate date;
    @BeforeEach
    void preparer() {
        ouidah = new Hotel("Ouidah");
        ouidah.ajouterChambre(new Suite(201, 150.0, true));
        client = new Client("Imdad", "imdad@mail.com", "0100000000");
        date = LocalDate.of(2026, 12, 25);
    }
    @Test
    void tarifHauteSaisonToujoursApplique() {
        Reservation r = ouidah.reserver(201, client, 1, date);
        r.setStrategie(new TarifHauteSaison());
        assertEquals(240.0, r.getTotal(), 0.001);
    }
    @Test
    void servicesALaCarteToujoursEmpilables() {
        Reservation r = ouidah.reserver(201, client, 2, date);
        r.setStrategie(new OptionSpa(new OptionPetitDejeuner(new TarifNormal())));
        assertEquals((200.0 + 12.0 + 30.0) * 2, r.getTotal(), 0.001);
    }
    @Test
    void alertesToujoursEnvoyeesAuChangementDeStatut() {
        Reservation r = ouidah.reserver(201, client, 1, date);
        ArrayList<String> alertes = new ArrayList<>();
        r.addObserver(reservation -> alertes.add(reservation.getStatus()));
        r.setStatus("Confirmée");
        assertEquals(1, alertes.size());
        assertEquals("Confirmée", alertes.get(0));
    }
}
import java.util.HashMap;
public class GroupeHotelier {
    private HashMap<String, Hotel> hotels = new HashMap<>();
    public void ajouterHotel(Hotel hotel) {
        if (hotels.containsKey(hotel.getNom())) {
            throw new IllegalArgumentException("Hôtel " + hotel.getNom() + " existe déjà");
        }
        hotels.put(hotel.getNom(), hotel);
    }
    public Hotel getHotel(String nom) {
        Hotel hotel = hotels.get(nom);
        if (hotel == null) {
            throw new IllegalArgumentException("Hôtel inconnu : " + nom);
        }
        return hotel;
    }
    public int nombreHotels() {
        return hotels.size();
    }
}
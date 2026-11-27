public class ChambreFactory {
    public static Chambre creer(String type, int numero, double rate) {
        switch (type) {
            case "Standard":
                return new Standard(numero, rate);
            case "Suite":
                return new Suite(numero, rate, true);
            case "Family":
                return new Family(numero, rate, 2);
            case "Junior Suite":
                return new JuniorSuite(numero, rate, true);
            default:
                throw new IllegalArgumentException("Type de chambre inconnu : " + type);
        }
    }
}
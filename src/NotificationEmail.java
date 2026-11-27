public class NotificationEmail implements CanalNotification {
    @Override
    public void send(Client client, String message) {
        System.out.println("Email envoyé à " + client.getEmail() + " : " + message);
    }
}
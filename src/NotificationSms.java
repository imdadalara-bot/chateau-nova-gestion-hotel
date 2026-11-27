public class NotificationSms implements CanalNotification {
    @Override
    public void send(Client client, String message) {
        System.out.println("SMS envoyé au " + client.getPhone() + " : " + message);
    }
}

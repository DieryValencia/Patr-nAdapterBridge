import java.util.Scanner;

// Implementation (Channel)
interface NotificationChannel {
    void send(String message);
}

// Concrete implementations
class EmailChannel implements NotificationChannel {
    public void send(String message) {
        System.out.println("📧 Sending Email: " + message);
    }
}

class SMSChannel implements NotificationChannel {
    public void send(String message) {
        System.out.println("📱 Sending SMS: " + message);
    }
}

// Incompatible class (Adaptee)
class WhatsAppAPI {
    public void sendWhatsApp(String text) {
        System.out.println("💬 Sending WhatsApp: " + text);
    }
}

// Adapter
class WhatsAppAdapter implements NotificationChannel {
    private WhatsAppAPI whatsAppAPI;

    public WhatsAppAdapter(WhatsAppAPI api) {
        this.whatsAppAPI = api;
    }

    @Override
    public void send(String message) {
        whatsAppAPI.sendWhatsApp(message);
    }
}

// Abstraction (Notification)
abstract class Notification {
    protected NotificationChannel channel;

    public Notification(NotificationChannel channel) {
        this.channel = channel;
    }

    public abstract void send(String message);
}

// Refined abstractions
class Alert extends Notification {
    public Alert(NotificationChannel channel) {
        super(channel);
    }

    public void send(String message) {
        channel.send("⚠️ [ALERT] " + message);
    }
}

class Reminder extends Notification {
    public Reminder(NotificationChannel channel) {
        super(channel);
    }

    public void send(String message) {
        channel.send("⏰ [REMINDER] " + message);
    }
}

class Message extends Notification {
    public Message(NotificationChannel channel) {
        super(channel);
    }

    public void send(String message) {
        channel.send("✉️ [MESSAGE] " + message);
    }
}

// Client
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the message:");
        String message = sc.nextLine();

        System.out.println("Select notification type:");
        System.out.println("1. Alert  2. Reminder  3. Message");
        int type = sc.nextInt();

        System.out.println("Select channel:");
        System.out.println("1. Email  2. SMS  3. WhatsApp");
        int channelOption = sc.nextInt();

        NotificationChannel channel;
        if (channelOption == 1) {
            channel = new EmailChannel();
        } else if (channelOption == 2) {
            channel = new SMSChannel();
        } else {
            channel = new WhatsAppAdapter(new WhatsAppAPI());
        }

        Notification notification;
        if (type == 1) {
            notification = new Alert(channel);
        } else if (type == 2) {
            notification = new Reminder(channel);
        } else {
            notification = new Message(channel);
        }

        notification.send(message);
        sc.close();
    }
}

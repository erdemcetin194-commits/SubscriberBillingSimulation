package CMPS.src;

import java.util.Date;
import java.util.Scanner;

public class Subscriber {
    private int s_id;
    private String name;
    private int age;
    private boolean isActive;
    private ServiceProvider s_provider;
    
    Invoice invoice;
    private static int idcount = 1000000;
    
    private int generateId() {
        return idcount++;
    }

    public Subscriber(String name, int age, ServiceProvider s_provider, double usageLimit){
        s_id = generateId();
        this.name = name;
        this.age = age;
        this.s_provider = s_provider;
        this.isActive = true;
        Date now = new Date();
        this.invoice = new Invoice(1000, now);
    }

    public void updateStatus() {
        this.isActive = this.invoice.isPaid();
    }

    public void makeVoiceCall(int minute, Subscriber reciever) {
        updateStatus();
        if(!isActive) {
            System.out.println("Cannot call due to your Inactivity.");
            return;
        }
        System.out.println(name + "calling" + reciever.getName());
        s_provider.calculateVoiceCallCost(minute, this);
    }

    public void sendMessage(int quantity, Subscriber receiver) {
        updateStatus();
        if(!isActive) {
            System.out.println("Cannot message due to your Inactivity.");
            return;
        }

        Scanner scan = new Scanner(System.in);

        for (int i = 1; i <= quantity; i++) {
            System.out.println("Enter message for " + receiver.getName() + ": ");
            String message = scan.nextLine();

            System.out.println(this.name + " sent message to " + receiver.getName() + ": " + message);
        }
        scan.close();
        s_provider.calculateMessageCost(quantity, this);
    }


    public void connectToInternet(double amount) {
        updateStatus();
        if(!isActive) {
            System.out.println("Cannot connect internet due to your Inactivity.");
            return;
        }
        System.out.println("Connected to internet successfully");
        s_provider.calculateInternetCost(amount, this);
    }

    public void changeServiceProvider(ServiceProvider newProvider) {
        updateStatus();
        if(!invoice.isPaid()) {
            System.out.println("Cannot change provider due to your outstanding invoice.");
            return;
        }
        this.s_provider = newProvider;
    }

    public int getS_id() { return s_id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public boolean isActive() { return isActive; }
    public ServiceProvider getServiceProvider() { return s_provider; }
    public Invoice getInvoice() { return invoice; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
}

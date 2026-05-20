package CMPS.src;

import java.time.LocalTime;
import java.util.ArrayList;

public class ServiceProvider {
    private static int idcount = 500;
    private int p_id;
    private String p_name;
    private double voiceCallCost;
    private double messageCost;
    private double internetCost;
    private int discountRatio; 
    private ArrayList<Subscriber> SubscriberList = new ArrayList<>();

    private int generateId() {
        return idcount++;
    }

    public ServiceProvider(String p_name, double voiceCallCost, double messageCost, double internetCost, int dRatio) {
        this.p_id = generateId();
        this.p_name = p_name;
        this.voiceCallCost = voiceCallCost;
        this.messageCost = messageCost;
        this.internetCost = internetCost;
        this.discountRatio = dRatio;
    }

    public double calculateVoiceCallCost(int minute, Subscriber caller) {
        double base = voiceCallCost * minute;
        double discount = 0.0;

        int age = caller.getAge();
        int hour = LocalTime.now().getHour();

        if (age >= 65 || age < 18) discount += 0.20;
        if (hour >= 22 || hour < 6) discount += 0.15;
        discount += discountRatio / 100.0;

        return base * (1 - discount);
    }

    public double calculateMessageCost(int quantity, Subscriber sender) {
        double base = messageCost * quantity;
        double discount = 0.0;

        int age = sender.getAge();
        if (age < 18) discount += 0.20;
        if (quantity >= 10) discount += 0.10;
        discount += discountRatio / 100.0;

        return base * (1 - discount);
    }

    public double calculateInternetCost(double amount, Subscriber user) {
        double base = internetCost * amount;
        double discount = 0.0;

        int age = user.getAge();
        int hour = LocalTime.now().getHour();

        if (age >= 65 || age < 18) discount += 0.20;
        if (hour >= 0 && hour < 6) discount += 0.30;
        discount += discountRatio / 100.0;

        return base * (1 - discount);
    }

    public boolean addSubscriber(Subscriber s) {
        if (s == null) return false;
        SubscriberList.add(s);
        return true;
    }

    public boolean removeSubscriber(Subscriber s) {
        if (s == null) return false;
        return SubscriberList.remove(s);
    }


    public int getP_id() {
        return p_id;
    }

    public String getP_name() {
        return p_name;
    }

    public double getVoiceCallCost() {
        return voiceCallCost;
    }

    public double getMessageCost() {
        return messageCost;
    }

    public double getInternetCost() {
        return internetCost;
    }

    public int getDiscountRatio() {
        return discountRatio;
    }

    public ArrayList<Subscriber> getSubscriberList() {
        return SubscriberList;
    }
}

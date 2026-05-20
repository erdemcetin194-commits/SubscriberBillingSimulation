package CMPS.src;

import java.util.ArrayList;
import java.util.Scanner;

public class SimulateSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Subscriber> subscribers = new ArrayList<>();
        ArrayList<ServiceProvider> providers = new ArrayList<>();

        while (true) {
            System.out.println("--- Communication System Menu ---");
            System.out.println("1. Create a new Service Provider");
            System.out.println("2. Create a new Subscriber");
            System.out.println("3. Voice Call");
            System.out.println("4. Messaging");
            System.out.println("5. Internet");
            System.out.println("6. Pay Invoice");
            System.out.println("7. Change Service Provider");
            System.out.println("8. Change Limit");
            System.out.println("9. List all Subscribers");
            System.out.println("10. List all Service Providers");
            System.out.println("11. Exit");
            System.out.print("Select an option: ");
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1 -> {
                    //New Service Provider
                    System.out.print("Service Provider Name: ");
                    String p_name = scanner.next();
                    System.out.print("Voice Call Cost: ");
                    double vCost = scanner.nextDouble();
                    System.out.print("Messaging Cost: ");
                    double mCost = scanner.nextDouble();
                    System.out.print("Internet Cost: ");
                    double iCost = scanner.nextDouble();
                    System.out.print("Discount Ratio: ");
                    int dRatio = scanner.nextInt();
                    ServiceProvider provider = new ServiceProvider(p_name, vCost, mCost, iCost, dRatio);
                    providers.add(provider);
                }

                    case 2 -> {
                        // New Subscriber
                        System.out.print("Name: ");
                        String name = scanner.next();
                        System.out.print("Age: ");
                        int age = scanner.nextInt();
                        System.out.print("Provider Name: ");
                        String provName = scanner.next();
                        System.out.print("Usage Limit: ");
                        double limit = scanner.nextDouble();
                        ServiceProvider selectedProvider = null;
                        for (ServiceProvider p : providers) {
                            if (p.getP_name().equalsIgnoreCase(provName)) {
                                selectedProvider = p;
                                break;
                            }
                        }
                        if (selectedProvider == null) {
                            System.out.println("Invalid provider name.");
                            break;
                        }
                        Subscriber subscriber = new Subscriber(name, age, selectedProvider, limit);
                        subscribers.add(subscriber);
                }

                    case 3 -> {
                        // Voice Call
                        System.out.print("Caller ID: ");
                        int callerId = scanner.nextInt();
                        System.out.print("Receiver ID: ");
                        int receiverId = scanner.nextInt();
                        System.out.print("Time (minutes): ");
                        int minutes = scanner.nextInt();
                        if (callerId < subscribers.size() && receiverId < subscribers.size()) {
                            subscribers.get(callerId).makeVoiceCall(minutes, subscribers.get(receiverId));
                        }
                }

                    case 4 -> {
                        // Messaging
                        System.out.print("Sender ID: ");
                        int senderId = scanner.nextInt();
                        System.out.print("Receiver ID: ");
                        int receiverMsgId = scanner.nextInt();
                        System.out.print("Quantity: ");
                        int quantity = scanner.nextInt();
                        if (senderId < subscribers.size() && receiverMsgId < subscribers.size()) {
                            subscribers.get(senderId).sendMessage(quantity, subscribers.get(receiverMsgId));
                        }
                }

                    case 5 -> {
                        // Internet
                        System.out.print("Subscriber ID: ");
                        int internetId = scanner.nextInt();
                        System.out.print("Amount (MB): ");
                        double amount = scanner.nextDouble();
                        if (internetId < subscribers.size()) {
                            subscribers.get(internetId).connectToInternet(amount);
                        }
                }

                    case 6 -> {
                        // Pay Invoice
                        System.out.print("Subscriber ID: ");
                        int payId = scanner.nextInt();
                        System.out.print("Amount: ");
                        double payAmount = scanner.nextDouble();
                        if (payId < subscribers.size()) {
                            subscribers.get(payId).getInvoice().pay(payAmount);
                        }
                }

                    case 7 -> {
                        // Change Provider
                        System.out.print("Subscriber ID: ");
                        int subId = scanner.nextInt();
                        System.out.print("New Provider Name: ");
                        String newProviderName = scanner.next();
                        ServiceProvider newProvider = null;
                        for (ServiceProvider p : providers) {
                            if (p.getP_name().equalsIgnoreCase(newProviderName)) {
                                newProvider = p;
                                break;
                            }
                        }
                        if (subId < subscribers.size() && newProvider != null) {
                            subscribers.get(subId).changeServiceProvider(newProvider);
                        } else {
                            System.out.println("Invalid subscriber ID or provider name.");
                        }
                }

                case 8 -> {
                    // Change Limit
                    System.out.print("Subscriber ID: ");
                    int limId = scanner.nextInt();
                    System.out.print("New Limit: ");
                    double newLimit = scanner.nextDouble();
                    if (limId < subscribers.size()) {
                        subscribers.get(limId).getInvoice().setUsageLimit(newLimit);
                    }
                }

                case 9 -> {
                    // List all Subscribers
                    for (int i = 0; i < subscribers.size(); i++) {
                        Subscriber s = subscribers.get(i);
                        System.out.println("ID: " + i + ", Active: " + s.isActive()
                                + ", Provider: " + s.getServiceProvider().getP_name()
                                + ", Invoice: " + s.getInvoice().getCurrentSpending());
                    }
                }

                case 10 -> {
                    // List all Service Providers
                    for (int i = 0; i < providers.size(); i++) {
                        ServiceProvider p = providers.get(i);
                        System.out.println("ID: " + i + ", Name: " + p.getP_name()
                                + ", Voice: " + p.getVoiceCallCost()
                                + ", Msg: " + p.getMessageCost()
                                + ", Net: " + p.getInternetCost()
                                + ", Discount: " + p.getDiscountRatio());
                    }
                }

                case 11 -> {
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                }

            }   
        }

        
    }


}

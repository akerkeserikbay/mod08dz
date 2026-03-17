// ================= DECORATOR PATTERN =================

interface Beverage {
    String getDescription();
    double cost();
}

// Base Drinks

class Espresso implements Beverage {
    public String getDescription() {
        return "Espresso";
    }

    public double cost() {
        return 2.0;
    }
}

class Tea implements Beverage {
    public String getDescription() {
        return "Tea";
    }

    public double cost() {
        return 1.5;
    }
}

class Latte implements Beverage {
    public String getDescription() {
        return "Latte";
    }

    public double cost() {
        return 3.0;
    }
}

class Mocha implements Beverage {
    public String getDescription() {
        return "Mocha";
    }

    public double cost() {
        return 3.5;
    }
}

// Decorator Base Class

abstract class BeverageDecorator implements Beverage {

    protected Beverage beverage;

    public BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public String getDescription() {
        return beverage.getDescription();
    }

    public double cost() {
        return beverage.cost();
    }
}

// Additions

class Milk extends BeverageDecorator {

    public Milk(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Milk";
    }

    public double cost() {
        return beverage.cost() + 0.5;
    }
}

class Sugar extends BeverageDecorator {

    public Sugar(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Sugar";
    }

    public double cost() {
        return beverage.cost() + 0.2;
    }
}

class WhippedCream extends BeverageDecorator {

    public WhippedCream(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Whipped Cream";
    }

    public double cost() {
        return beverage.cost() + 0.7;
    }
}

class Syrup extends BeverageDecorator {

    public Syrup(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Syrup";
    }

    public double cost() {
        return beverage.cost() + 0.6;
    }
}


// ================= ADAPTER PATTERN =================

// Target Interface

interface IPaymentProcessor {
    void processPayment(double amount);
}

// Existing System

class PayPalPaymentProcessor implements IPaymentProcessor {

    public void processPayment(double amount) {
        System.out.println("Payment processed using PayPal: $" + amount);
    }
}

// Third Party System

class StripePaymentService {

    public void makeTransaction(double totalAmount) {
        System.out.println("Payment processed using Stripe: $" + totalAmount);
    }
}

// Adapter

class StripePaymentAdapter implements IPaymentProcessor {

    private StripePaymentService stripeService;

    public StripePaymentAdapter(StripePaymentService stripeService) {
        this.stripeService = stripeService;
    }

    public void processPayment(double amount) {
        stripeService.makeTransaction(amount);
    }
}

// Another third-party service

class CryptoPaymentService {

    public void sendCrypto(double value) {
        System.out.println("Payment processed using Crypto: $" + value);
    }
}

// Adapter for Crypto

class CryptoPaymentAdapter implements IPaymentProcessor {

    private CryptoPaymentService cryptoService;

    public CryptoPaymentAdapter(CryptoPaymentService cryptoService) {
        this.cryptoService = cryptoService;
    }

    public void processPayment(double amount) {
        cryptoService.sendCrypto(amount);
    }
}

// ================= MAIN CLIENT =================

public class Main {

    public static void main(String[] args) {

        System.out.println("=== Decorator Pattern (Cafe Orders) ===");

        Beverage drink = new Espresso();
        drink = new Milk(drink);
        drink = new Sugar(drink);

        System.out.println(drink.getDescription());
        System.out.println("Cost: $" + drink.cost());

        Beverage drink2 = new Latte();
        drink2 = new WhippedCream(drink2);
        drink2 = new Syrup(drink2);

        System.out.println(drink2.getDescription());
        System.out.println("Cost: $" + drink2.cost());


        System.out.println("\n=== Adapter Pattern (Payments) ===");

        IPaymentProcessor paypal = new PayPalPaymentProcessor();
        paypal.processPayment(50);

        StripePaymentService stripeService = new StripePaymentService();
        IPaymentProcessor stripeAdapter = new StripePaymentAdapter(stripeService);
        stripeAdapter.processPayment(75);

        CryptoPaymentService cryptoService = new CryptoPaymentService();
        IPaymentProcessor cryptoAdapter = new CryptoPaymentAdapter(cryptoService);
        cryptoAdapter.processPayment(100);
    }
}
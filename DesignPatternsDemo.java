
interface PaymentStrategy {                                                   //Strategy
    void pay(int amount);
}

class CreditCardPayment implements PaymentStrategy {
    private static final double commission = 0.02; // 2%
    public void pay(int amount) {
        int total = (int) (amount + (amount * commission));
        System.out.println("Оплата картой: сумма " + amount + " руб. + 2% коммиссия итого: " + total + " руб.");
    }
}

class PayPalPayment implements PaymentStrategy {
    private static final double commission = 0.035;
    public void pay(int amount) {
        int total = (int) (amount + (amount * commission));
        System.out.println("оплата PayPal: сумма " + amount + " руб. + 3.5% коммиссия итого: " + total + " руб.");
    }
}

class ShoppingCart {
    private PaymentStrategy strategy;

    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void checkout(int total) {
        if (strategy != null) {
            strategy.pay(total);
        } else {
            System.out.println("Стратегия оплаты не выбрана!");
        }
    }
}                                                                               //Strategy/


abstract class SupportHandler {                                                 //ChainOfResponsibility
    protected SupportHandler next;

    public void setNext(SupportHandler next) {
        this.next = next;
    }

    public abstract void handleRequest(String request);
}

class Level1Support extends SupportHandler {
    public void handleRequest(String request) {
        System.out.println("Level 1: Получил запрос  '" + request + "'");
        
        if ("простая проблема".equals(request)) {
            System.out.println("Level 1: Решаю простую проблему.\n");
        } else {
            System.out.println("Level 1: Ничего не понятно. Передаю дальше...");
            if (next != null) {
                next.handleRequest(request);
            }
        }
    }
}

class Level2Support extends SupportHandler {
    public void handleRequest(String request) {
        System.out.println("Level 2: Получил запрос  '" + request + "'");
        
        if ("простая проблема".equals(request)) {
            System.out.println("Level 2: Решаю простую проблему.\n");
        } else {
            System.out.println("Level 2: Не мой уровень. Передаю дальше...");
            if (next != null) {
                next.handleRequest(request);
            }
        }
    }
}

class Level3Support extends SupportHandler {
    public void handleRequest(String request) {
        System.out.println("Level 3: Решаю сложную проблему.\n");
    }
}                                                                           //ChainOfResponsibility/


class Computer {                                                            //Builder
    private String cpu;
    private String ram;
    private String storage;

    private Computer(Builder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
    }

    @Override
    public String toString() {
        return "Computer - " +
                "cpu='" + cpu + '\'' +
                ", ram='" + ram + '\'' +
                ", storage='" + storage + '\'' ;
    }

    static class Builder {
        private String cpu;
        private String ram;
        private String storage;

        public Builder setCpu(String cpu) {
            this.cpu = cpu;
            return this;
        }

        public Builder setRam(String ram) {
            this.ram = ram;
            return this;
        }

        public Builder setStorage(String storage) {
            this.storage = storage;
            return this;
        }

        public Computer build() {
            return new Computer(this);
        }
    }
}                                                                           //Builder/



interface Document {                                                               //Proxy
    void display();
}

class RealDocument implements Document {
    private String filename;
    private String content;

    public RealDocument(String filename) {
        this.filename = filename;
        loadFromDatabase();
    }

    private void loadFromDatabase() {
        System.out.println("Загружаю документ '" + filename + "' из базы данных.");
        this.content = "Содержимое секретного документа: ...";
    }

    public void display() {
        System.out.println("Открываю документ '" + filename + "':");
        System.out.println(content);
    }
}

class DocumentProxy implements Document {
    private String filename;

    private RealDocument realDocument;

    public DocumentProxy(String filename) {
        this.filename = filename;

        System.out.println("Прокси создан для документа: '" + filename + "'");

    }

    public void display() {
        if (realDocument == null) {
            realDocument = new RealDocument(filename);
        }

        realDocument.display();
    }
}                                                                                  //Proxy/



interface Coffee {                                                                  //Decorator
    String getDescription();
    double getCost();
}

class SimpleCoffee implements Coffee {
    public String getDescription() { return "Простой кофе"; }
    public double getCost() { return 2.0; }
}

abstract class CoffeeDecorator implements Coffee {
    protected Coffee decoratedCoffee;

    public CoffeeDecorator(Coffee coffee) {
        this.decoratedCoffee = coffee;
    }

    public String getDescription() {
        return decoratedCoffee.getDescription();
    }

    public double getCost() {
        return decoratedCoffee.getCost();
    }
}

class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    public String getDescription() {
        return decoratedCoffee.getDescription() + ", молоко";
    }

    public double getCost() {
        return decoratedCoffee.getCost() + 0.5;
    }
}

class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    public String getDescription() {
        return decoratedCoffee.getDescription() + ", сахар";
    }

    public double getCost() {
        return decoratedCoffee.getCost() + 0.2;
    }
}                                                                                       //Decorator/


                                                                                         //Adapter
interface Transport {
    void move(); // Единый способ передвижения
}

// === Машина — едет по дороге ===
class Car {
    public void drive() {
        System.out.println("Машина едет.");
    }
}
class CarAdapter implements Transport {
    private Car car;

    public CarAdapter(Car car) {
        this.car = car;
    }

    @Override
    public void move() {
        car.drive();
    }
}
class Camel {
    public void walk() {
        System.out.println("Верблюд идёт.");
    }
}

class CamelAdapter implements Transport {
    private Camel camel;

    public CamelAdapter(Camel camel) {
        this.camel = camel;
    }

    @Override
    public void move() {
        System.out.println("адаптер: 'Верблюд теперь - транспорт'");
        camel.walk();
    }
}

class Traveler {
    private Transport transport;

    public Traveler(Transport transport) {
        this.transport = transport;
    }

    public void startJourney() {   
        transport.move();
    }

    public void setTransport(Transport transport) {
        this.transport = transport;
    }
}                                                                           //Adapter/



                                                                            // TESTS
public class DesignPatternsDemo {

    public static void main(String[] args) {
        System.out.println("Паттерн: Стратегия");
        testStrategy();

        System.out.println("\nПаттерн: Цепочка обязанностей");
        testChainOfResponsibility();

        System.out.println("\nПаттерн: Билдер");
        testBuilder();

        System.out.println("\nПаттерн: Прокси");
        testProxy();

        System.out.println("\nПаттерн: Декоратор");
        testDecorator();

        System.out.println("\nПаттерн: Адаптер");
        testAdapter();
    }

    static void testStrategy() {
        ShoppingCart cart = new ShoppingCart();
        cart.setPaymentStrategy(new CreditCardPayment());
        cart.checkout(500);

        cart.setPaymentStrategy(new PayPalPayment());
        cart.checkout(300);
    }

    static void testChainOfResponsibility() {
        SupportHandler level1 = new Level1Support();
        SupportHandler level2 = new Level2Support();
        SupportHandler level3 = new Level3Support();

        level1.setNext(level2);
        level2.setNext(level3);

        level1.handleRequest("простая проблема");
        level1.handleRequest("средняя проблема");
        level1.handleRequest("сложная проблема");
    }

    static void testBuilder() {
        Computer computer = new Computer.Builder()
                .setCpu("Intel i9")
                .setRam("32GB")
                .setStorage("1TB NVMe SSD")
                .build();
        System.out.println(computer);
    }

    static void testProxy() {
        Document doc1 = new DocumentProxy("doc.docx");
        doc1.display();
        doc1.display(); //повторный из кеша
    }

    static void testDecorator() {
        Coffee coffee = new SimpleCoffee();
        System.out.println("  "+coffee.getDescription() + ": $" + coffee.getCost());

        coffee = new MilkDecorator(coffee);
        System.out.println("  "+coffee.getDescription() + ": $" + coffee.getCost());

        coffee = new SugarDecorator(coffee);
        System.out.println(" " +coffee.getDescription() + ": $" + coffee.getCost());
    }

    static void testAdapter() {
    
        Car car = new Car();
        Transport carTransport = new CarAdapter(car);
        Traveler traveler = new Traveler(carTransport);
        traveler.startJourney();

        Camel camel = new Camel();
        Transport camelTransport = new CamelAdapter(camel);
        traveler.setTransport(camelTransport);
        traveler.startJourney();
    }
}
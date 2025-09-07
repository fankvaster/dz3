package main;

import main.adapter.LegacyPrinter;
import main.adapter.ModernPrinter;
import main.adapter.PrinterAdapter;
import main.builder.Computer;
import main.chain.ConsoleLogger;
import main.chain.ErrorLogger;
import main.chain.FileLogger;
import main.chain.Logger;
import main.decorator.Coffee;
import main.decorator.MilkDecorator;
import main.decorator.SimpleCoffee;
import main.decorator.SugarDecorator;
import main.proxy.Image;
import main.proxy.ProxyImage;
import main.strategy.CreditCardPayment;
import main.strategy.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Strategy Pattern ===");
        ShoppingCart cart = new ShoppingCart();
        cart.setPaymentStrategy(new CreditCardPayment("1234-5678-9012-3456"));
        cart.checkout(100);

        System.out.println("\n=== Chain of Responsibility ===");
        Logger chain = getChainOfLoggers();
        chain.logMessage(Logger.INFO, "This is an information.");
        chain.logMessage(Logger.DEBUG, "This is a debug level information.");
        chain.logMessage(Logger.ERROR, "This is an error information.");

        System.out.println("\n=== Builder Pattern ===");
        Computer computer = new Computer.ComputerBuilder()
                .setCPU("Intel i7")
                .setRAM("16GB")
                .setStorage("1TB SSD")
                .build();
        System.out.println(computer);

        System.out.println("\n=== Proxy Pattern ===");
        Image image = new ProxyImage("test.jpg");
        image.display(); // Loading happens here
        image.display(); // Loading skipped

        System.out.println("\n=== Decorator Pattern ===");
        Coffee coffee = new SimpleCoffee();
        coffee = new MilkDecorator(coffee);
        coffee = new SugarDecorator(coffee);
        System.out.println(coffee.getDescription() + " Cost: $" + coffee.getCost());

        System.out.println("\n=== Adapter Pattern ===");
        ModernPrinter printer = new PrinterAdapter(new LegacyPrinter());
        printer.print("Hello with adapter!");
    }

    private static Logger getChainOfLoggers() {
        Logger errorLogger = new ErrorLogger(Logger.ERROR);
        Logger fileLogger = new FileLogger(Logger.DEBUG);
        Logger consoleLogger = new ConsoleLogger(Logger.INFO);

        errorLogger.setNextLogger(fileLogger);
        fileLogger.setNextLogger(consoleLogger);

        return errorLogger;
    }
}

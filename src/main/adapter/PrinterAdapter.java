package main.adapter;

// Адаптер
public class PrinterAdapter implements ModernPrinter {
    private LegacyPrinter legacyPrinter;

    public PrinterAdapter(LegacyPrinter legacyPrinter) {
        this.legacyPrinter = legacyPrinter;
    }

    @Override
    public void print(String content) {
        legacyPrinter.printDocument("BLACK-WHITE: " + content);
    }

    @Override
    public void printColor(String content) {
        legacyPrinter.printDocument("COLOR: " + content);
    }
}

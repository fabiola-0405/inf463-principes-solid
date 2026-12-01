package inf4067.solid.srp.good;

public class MainSRP {
    public static void main(String[] args) {
        BookSRP book = new BookSRP("Les principes SOLID", "Etudiants de M1-GL", "Révision des principes SOLID");
        BookPrinter printer = new BookPrinter();
        BookSaver saver = new BookSaver();
        BookBusinessLogic logic = new BookBusinessLogic();

        printer.printToScreen(book);
        printer.printToHTML(book);
        saver.saveToDatabase(book);
        saver.saveToFile(book, "solid.txt");
        logic.emprunter(book, "Marcial");
        logic.autreService(book);
    }
}

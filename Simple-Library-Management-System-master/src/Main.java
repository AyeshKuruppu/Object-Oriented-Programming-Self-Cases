//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Resource textBook = new TextBook("T101","Java Programming","James Gosling");
        Resource referenceBook = new ReferenceBook("R202","Data Structures","Mark Allen");

        System.out.println("Calculate Fine for TextBook (5 days) : " + textBook.calculateFine(5));
        System.out.println("Calculate Fine for ReferenceBook (5 days) : " + referenceBook.calculateFine(5));

        textBook.search("Java Programming");
        referenceBook.search("Data Structures","Mark Allen");

        System.out.println("Total Books Added : " + Library.totalCountOfBooks);
        System.out.println("Library : " + Library.libraryName);


    }
}
public class TextBook extends Resource{

    TextBook(String ISBN,String title,String author){
        super(ISBN,title,author);
    }

    @Override
    int calculateFine(int days){
        return days * 15;
    }
}

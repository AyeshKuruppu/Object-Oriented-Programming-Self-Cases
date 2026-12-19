public class ReferenceBook extends Resource{

    ReferenceBook(String ISBN,String title,String author){
        super(ISBN,title,author);
    }

    @Override
    int calculateFine(int days){
        return days * 30;
    }
}

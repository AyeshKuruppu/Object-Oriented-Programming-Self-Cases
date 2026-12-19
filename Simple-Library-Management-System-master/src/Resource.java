public class Resource {

    final String ISBN;
    String title;
    String author;

    Resource(String ISBN,String title,String author){
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;
    }

    int calculateFine(int days){
        return days * 10;
    }

    void search(String title){
        if(this.title.equals(title)){
            System.out.println("Book Found : " + title);
        }else{
            System.out.println("Book is not Found");
        }
    }

    void search(String title,String author){
        if(this.title.equals(title) && this.author.equals(author)){
            System.out.println("Book found : " + title + " by " + author);
        }else{
            System.out.println("Book not Found");
        }
    }
}

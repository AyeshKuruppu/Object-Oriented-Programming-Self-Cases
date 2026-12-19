abstract public class Product {

     private final String productID;
     private final String storeName;
     private String productName;
     private double productPrice;

    public Product(String productID,String storeName,String productName,double productPrice){
        this.productID = productID;
        this.storeName = storeName;
        this.productName = productName;
        this.productPrice = productPrice;
    }

    public String getProductID(){
        return this.productID;
    }

    public String getStoreName(){
        return this.storeName;
    }

    public String getProductName(){
        return this.productName;
    }

    public double getProductPrice(){
        return this.productPrice;
    }

    public void setProductPrice(double productPrice){
        this.productPrice = productPrice;
    }

    abstract public void displayDetails();
}

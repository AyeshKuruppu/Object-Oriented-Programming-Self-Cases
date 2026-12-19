public class FoodItem extends Product implements BillLabel{

    public FoodItem(String productID,String storeName,String productName,double productPrice){
        super(productID,storeName,productName,productPrice);
    }

    public double calculatePrice(){
        return getProductPrice();
    }

    public double calculatePrice(double discount){
        return getProductPrice() - discount;
    }

    public void displayDetails(){
        System.out.println("========== Food Item ==========");
        System.out.println("Price : " + calculatePrice());
        System.out.println("Price After Discount : " + calculatePrice(50));

        printBill();

    }

    public void printBill(){
        System.out.println("========== Food Item Details ==========");
        System.out.println("Product Name : " + getProductName());
        System.out.println("Bill Printed Successfully");
    }
}

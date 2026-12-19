//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        FoodItem foodItem = new FoodItem("P101","Cargils","Bread",150);
        foodItem.setProductPrice(150);
        System.out.println(foodItem.calculatePrice());
        System.out.println(foodItem.calculatePrice(50));

        foodItem.displayDetails();
        System.out.println("**************************************************************");

        ElectronicItem electronicItem = new ElectronicItem("P202","Singer","Electric Kettle",5000);
        System.out.println(electronicItem.calculatePrice());
        System.out.println(electronicItem.calculatePrice(50));

        electronicItem.displayDetails();
    }
}
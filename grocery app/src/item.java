import java.util.Scanner;

public class item {
    Scanner sc = new Scanner(System.in);
    String item = "Wheat";
    int price = 1200;
    int quantity = sc.nextInt();
    int baseprice;
    public void checkcart(){
        if(quantity == 0){
            System.out.println("your cart is empty");
        } else if (quantity < 0) {
            System.out.println("error beacuse cart cannot be zero");
        }else{
            System.out.println("user entered the quantity of wheat:"+quantity);
        }
        baseprice = this.price;
    }
    public void getbill(){
        int bill = 0;
        System.out.println("the price of"+" "+quantity+" "+"units of wheat is:₹"+baseprice*quantity);
        bill += this.price;
        System.out.println("\n--------Bill-------------");
        System.out.println("the total bill is:₹"+bill * quantity);
        System.out.println("---------------------------");
    }
}

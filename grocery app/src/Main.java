import java.util.*;
public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to wheat wallah");
        System.out.println("the price of one unit of wheat is ₹1200");
        System.out.print("please enter the quantity of wheat in units:");
        item wheat = new item();
        wheat.checkcart();
        wheat.getbill();
    }
}
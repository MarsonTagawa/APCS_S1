/*
    Lecture note example - Input!!
*/
import java.util.Scanner;

class LectureInput{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        double item1Price = 2.59;
        double item2Price = 1.99;
        double item3Price = 4.35;
        System.out.println();
        System.out.println("いらしゃいませ！");
        System.out.println();
        System.out.println("menu:");
        System.out.println("お寿司🍣 - $" + item1Price);
        System.out.println("味噌汁🍲 - $" + item2Price);
        System.out.println("おにぎり🍙 - $" + item3Price);
        System.out.println();
        
        
        System.out.println("Order for?");
        String name = sc.nextLine();
        System.out.println();
        
        System.out.println("how many お寿司🍣 would you like？");
        int quantity1 = sc.nextInt();
        
        System.out.println("how many 味噌汁🍲 would you like？");
        int quantity2 = sc.nextInt();
        
        System.out.println("how many おにぎり🍙 would you like？");
        int quantity3 = sc.nextInt();
        
        System.out.println();
        
        
        
        double total1 = item1Price * quantity1;
        double total2 = item2Price * quantity2;
        double total3 = item3Price * quantity3;
        double currentTotal = total1 + total2 + total3;
        
        System.out.println("What percent would you like to tip?");
        System.out.print("%");
        double tipPercent = sc.nextInt();
        double tip = currentTotal * tipPercent;
        double grandTotal = currentTotal + tip;
        
        
        System.out.println("🧾 " + name + "'s Receipt:");
        System.out.println(quantity1 + "x お寿司🍣 (" + item1Price + ") = " + total1);
        System.out.println(quantity2 + "x 味噌汁🍲 (" + item2Price + ") = " + total2);
        System.out.println(quantity3 + "x おにぎり🍙 (" + item3Price + ") = " + total3);
        System.out.println("Tip (" + tipPercent + "%) = " + tip);
        System.out.println("------------------------------------------");
        System.out.println("Grand Total = " + grandTotal);
        System.out.println("------------------------------------------");
        System.out.println("Thanks for dining!");
	}
}
import java.util.Scanner;

public class Bill {
    
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int dosa_price=50;
int idli_price=25;
int coldDrink_price=50;

System.out.println("Welcome to Sohan's Restaurant");
System.out.println("***********Our Menu*****************");
System.out.println("Dosa :" + dosa_price +  "Rs.");
System.out.println("Idli :" + idli_price +  "Rs.");
System.out.println("ColdDrink :" + coldDrink_price +  "Rs.");
System.out.println("Enter Your Name: ");
String name=sc.nextLine();
System.out.println("Enter Your Choice: ");
System.out.println("Dosa :");
int dosa_quantity=Integer.parseInt(sc.nextLine());
System.out.println("Idli :");
int idli_quantity=Integer.parseInt(sc.nextLine());
System.out.println("ColdDrink :");
int coldDrink_quantity=Integer.parseInt(sc.nextLine());

System.out.println("**********"+name+"'s Bill************");
int dosa_total=dosa_quantity*dosa_price;
int idli_total=idli_quantity*idli_price;
int coldDrink_total=coldDrink_quantity*coldDrink_price;

System.out.println("Dosa "+dosa_quantity+" x Rs."+dosa_price+"="+dosa_total);
System.out.println("Idli "+idli_quantity+" x Rs."+idli_price+"="+idli_total);
System.out.println("ColdDrink "+coldDrink_quantity+" x Rs."+coldDrink_price+"="+coldDrink_total);
System.out.println("----------------------------------------------");
System.out.println("Total Bill : Rs."+(dosa_total+idli_total+coldDrink_total));
System.out.println("----------------------Thanku for coming------------------");


}

}

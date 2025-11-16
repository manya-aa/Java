import java.util.Scanner;
public class ElectricityBill{

static float bill(int units){
    
float total=0;

if (units>200) {
   total+=(units-200)*3.5;
   units=200;
}
if(units>100){
     total+=(units-100)*2.5;
   units=100;
}
if(units>0){
total+=(units*1.5);
}

return total;
}

public static void main(String[] args){

Scanner sc=new Scanner(System.in);
System.out.println("Enter the units: ");
int units= Integer.parseInt(sc.nextLine());

System.out.println(bill(units));

}


}
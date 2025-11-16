
import java.util.Scanner;
public class PowerOfTwo {

    public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter number :");
int num=Integer.parseInt(sc.nextLine());
if(num & (num-1)==0){
    System.out.println("Power of 2");
}
else {
    System.out.println("Not a power of 2");
}

}
}

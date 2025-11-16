import java.util.Scanner;
public class LCM {
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int a = Integer.parseInt(sc.nextLine());
int b = Integer.parseInt(sc.nextLine());

if(a<b){
    int temp=a;
    a=b;
    b=temp;
}

while (true){

if(a%b==0){
    System.out.println("THhe LCM is :" + a);
    break;
}

a+=a;

}



}

}

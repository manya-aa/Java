public class voidPower {

static void power(int num, int pow, int ans){

if(pow==0){
    System.out.println(ans);
    return;
}

power(num,pow-1,ans*num);


}


public static void main(String[] args) {
    
power(2,3,1);


}



}

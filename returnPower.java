public class returnPower {

static int pow(int num,int pow){

if(pow==0)return 1;

return num*pow(num,pow-1);

}

    public static void main(String[] args) {
        
System.out.println(pow(2,4));


    }
}

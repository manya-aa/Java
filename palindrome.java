public class palindrome {

static boolean fun(int ori,int num,int rev){

if(num<=0){
    return (ori==rev);
}


return fun(ori,num/10, (rev*10)+(num%10));


}



    public static void main(String[] args) {
        System.out.println(fun(1232,1232,0));
    }
}

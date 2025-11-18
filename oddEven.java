public class oddEven {
    
static void func(int num, int odd, int eve){
    if(num<=0){
        System.out.print(odd+" "+eve);
        return;
    }

if((num%10)%2==0)eve++;
else odd++;

func(num/10,odd,eve);

}

public static void main(String[] args) {
    
func(1234,0,0);



}





}







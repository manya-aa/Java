public class Main {

    static int[] countDigits(int n) {
        // Base case: no digits left
        if (n == 0) return new int[]{0, 0};

        int[] res = countDigits(n / 10);   // recursive step
        int digit = n % 10;

        if (digit % 2 == 0) res[1]++;      // even
        else res[0]++;                     // odd

        return res;
    }

    public static void main(String[] args) {
        int num = 57281;
        int[] ans = countDigits(num);

        System.out.println("Odd: " + ans[0]);
        System.out.println("Even: " + ans[1]);
    }
}

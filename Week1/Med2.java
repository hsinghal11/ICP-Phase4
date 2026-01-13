package Week1;

import java.util.*;

public class Med2 {
    public static void main(String[] args) {
        int n = 100_000_00;
        System.out.println(countPrimes(n));
    }

    public static int countPrimes(int n) {
        if(n==0) return 0;
        if(n==1) return 0;
        boolean[] isPrime = new boolean[n];
        Arrays.fill(isPrime, true);
        isPrime[0] = false;
        isPrime[1] = false;

        for (int i = 2; i * i < n; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j < n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        int ans = 0;
        for(boolean flag: isPrime){
            if(flag) ans++;
        }

        return ans;
    }
}

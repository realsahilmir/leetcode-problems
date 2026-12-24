import java.util.Arrays;
public class CountPrimes204{
    //solution1 - Brute Force T.C O(n^2) S.C O(1)
    
    // class Solution {
    // public int countPrimes(int n) {
    //     int count = 0;

    //     for (int i = 2; i < n; i++) {
    //         boolean prime = true;

    //         for (int j = 2; j * j <= i; j++) {
    //             if (i % j == 0) {
    //                 prime = false;
    //                 break;
    //             }
    //         }

    //         if (prime) {
    //             count++;
    //         }
    //     }

    //     return count;
    // }
//  }
    
    //solution2 - Sieve of Eratosthenes T.C O(nlog(logn)) S.C O(n)
    class Solution {
        public int countPrimes(int n) {
            if (n <= 2) {
                return 0;
            }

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

            int count = 0;
            for (boolean prime : isPrime) {
                if (prime) {
                    count++;
                }
            }

            return count;
        }
    }
}
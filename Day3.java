public class Day3 {

    public static boolean isPrime(int n) {
        if (n == 2) {
            return true;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void printPrimeInRange(int si, int ei) {
        for (int i = si; i <= ei; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {

        // Q1. Print all prime numbers in a given range.
        // Example:
        // Input: 10 30
        // Output: 11 13 17 19 23 29
        printPrimeInRange(10, 30);

        // TODO: Write your code here

        // Q2. Find the second-largest distinct element in an array
        // without using sorting.
        // Example:
        // Input: [12, 35, 1, 10, 34, 1]
        // Output: 34

        // TODO: Write your code here

        // Q3. Find the maximum subarray sum using Kadane's Algorithm.
        // Example:
        // Input: [-2, 1, -3, 4, -1, 2, 1, -5, 4]
        // Output: 6

        // TODO: Write your code here

        // Q4. Check whether two strings are anagrams of each other.
        // Example:
        // Input: "listen", "silent"
        // Output: true

        // TODO: Write your code here

        // Q5. Create a BankAccount class.
        // Requirements:
        // 1. Private fields: accountHolder and balance.
        // 2. Create a constructor.
        // 3. Create a deposit() method.
        // 4. Create a withdraw() method.
        // 5. Create a displayBalance() method.
        // 6. Do not allow invalid deposit/withdrawal amounts.
        // 7. Do not allow withdrawal exceeding the balance.
        //
        // Example:
        // Account Holder: Rahul
        // Initial Balance: 5000
        // Deposit: 2000
        // Withdraw: 1500
        // Final Balance: 5500

        // TODO: Write your code here

    }

    // Create your methods below.

}
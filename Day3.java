
import java.util.HashMap;

public class Day3 {

    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }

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

    public static int kadanAlgorithm(int arr[]) {
        int ms = arr[0];
        int cs = arr[0];
        for (int i = 1; i < arr.length; i++) {
            cs = Math.max(arr[i], cs + arr[i]);
            ms = Math.max(cs, ms);
        }
        return ms;
    }

    public static boolean isAnagram(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }
        HashMap<Character, Integer> hm = new HashMap<>();
        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            hm.put(ch, hm.getOrDefault(ch, 0) + 1);
        }
        for (int i = 0; i < s2.length(); i++) {
            char ch = s2.charAt(i);
            if (!hm.containsKey(ch)) {
                return false;
            }
            hm.put(ch, hm.get(ch) - 1);
            if (hm.get(ch) == 0) {
                hm.remove(ch);
            }
        }
        return hm.isEmpty();
    }

    public static class BankAccount {
        private String accountHolder;
        private int balance;

        public BankAccount(String ah, int bal) {
            this.accountHolder = ah;
            if (bal >= 0) {
                this.balance = bal;
            } else {
                this.balance = 0;
            }
        }

        void deposit(int n) {
            if (n <= 0) {
                System.out.println("Invalid deposit amount");
                return;
            }
            balance += n;
            System.out.println("amount deposit" + n);
        }

        void withdraw(int n) {
            if (n <= 0) {
                System.out.println("Invalid withdraw amount");
                return;
            }
            if (n > balance) {
                System.out.println("Insufficient balance");
                return;
            }
            balance -= n;
            System.out.println("amount withdraw" + n);
        }

        int displayBalance() {
            return this.balance;
        }

    }

    public static int secondLargest(int arr[]) {

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] > secondLargest && arr[i] != largest) {
                secondLargest = arr[i];
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            return -1;
        }

        return secondLargest;
    }

    public static void main(String[] args) {

        // Q1. Print all prime numbers in a given range.
        // Example:
        // Input: 10 30
        // Output: 11 13 17 19 23 29

        // TODO: Write your code here
        printPrimeInRange(10, 30);

        // Q2. Find the second-largest distinct element in an array
        // without using sorting.
        // Example:
        // Input: [12, 35, 1, 10, 34, 1]
        // Output: 34
        int arr2[] = { 12, 35, 1, 10, 34, 1 };

        // TODO: Write your code here
        System.out.println(secondLargest(arr2));

        // Q3. Find the maximum subarray sum using Kadane's Algorithm.
        // Example:
        // Input: [-2, 1, -3, 4, -1, 2, 1, -5, 4]
        // Output: 6
        int arr1[] = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };

        // TODO: Write your code here
        System.out.println(kadanAlgorithm(arr1));

        // Q4. Check whether two strings are anagrams of each other.
        // Example:
        // Input: "listen", "silent"
        // Output: true

        // TODO: Write your code here
        System.out.println(isAnagram("listen", "silent"));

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
        BankAccount user1 = new BankAccount("Rahul", 5000);
        user1.deposit(2000);
        user1.withdraw(1500);
        System.out.println(user1.displayBalance());

    }

    // Create your methods below.

}
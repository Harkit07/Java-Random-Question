
import java.util.HashMap;
import java.util.LinkedList;

public class Day4 {

    public static int secondLargest(int arr[]) {

        int secondLargest = Integer.MIN_VALUE;
        int largest = Integer.MIN_VALUE;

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

    public static int sum(int n) {
        if (n == 0) {
            return 0;
        }
        return (n % 10) + sum(n / 10);
    }

    public static boolean isAnagram(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        HashMap<Character, Integer> hm = new HashMap<>();
        for (int i = 0; i < str1.length(); i++) {
            char ch = str1.charAt(i);
            hm.put(ch, hm.getOrDefault(ch, 0) + 1);
        }
        for (int i = 0; i < str2.length(); i++) {
            char ch = str2.charAt(i);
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

    public static boolean isPowof2(int n) {
        if (n <= 0) {
            return false;
        }
        return (n & (n - 1)) == 0;
    }

    public static int midInLL(LinkedList<Integer> ll) {
        if (ll.isEmpty()) {
            return -1;
        }

        int mid = ll.size() / 2;
        return ll.get(mid);
    }

    public static void main(String[] args) {

        // Q1. (Day 2 - Arrays | Easy)
        // Find the second-largest element in an array.
        // Input: [10, 5, 20, 8, 15]
        // Output: 15
        // Time Complexity: O(n)

        int[] arr = { 10, 5, 20, 8, 15 };

        // TODO: Write your code here
        System.out.println(secondLargest(arr));

        // Q2. (Day 6 - Recursion | Easy)
        // Write a recursive function to calculate the sum of digits.
        // Input: 1234
        // Output: 10
        // Time Complexity: O(n), where n is the number of digits.

        int num = 1234;

        // TODO: Write your code here
        System.out.println(sum(num));

        // Q3. (Day 3 - Strings | Medium)
        // Check whether two strings are anagrams or not.
        // Input: "race", "care"
        // Output: true
        // Time Complexity: O(n)

        String str1 = "race";
        String str2 = "care";

        // TODO: Write your code here
        System.out.println(isAnagram(str1, str2));

        // Q4. (Day 4 - Bit Manipulation | Medium)
        // Check whether a number is a power of 2 using bit manipulation.
        // Input: 16
        // Output: true
        // Time Complexity: O(1)

        int n = 16;

        // TODO: Write your code here
        System.out.println(isPowof2(n));

        // Q5. (Day 10 - Linked List | Medium)
        // Find the middle element of a linked list.
        // Input: 1 -> 2 -> 3 -> 4 -> 5
        // Output: 3
        // Time Complexity: O(n)
        LinkedList<Integer> ll = new LinkedList<>();
        ll.add(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);

        // TODO: Create a linked list and find its middle element.
        System.out.println(midInLL(ll));

    }

}

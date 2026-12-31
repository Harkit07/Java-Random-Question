
import java.util.Stack;

public class Day11 {
    public static int secondLargest(int arr[]) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] > secondLargest && largest != arr[i]) {
                secondLargest = arr[i];
            }
        }
        return secondLargest;
    }

    public static boolean isPalindrome(String str, int i, int n) {
        if (i >= n / 2) {
            return true;
        }
        if (str.charAt(i) != str.charAt(n - i - 1)) {
            return false;
        }
        return isPalindrome(str, i + 1, n);
    }

    public static void nextGreater(int arr[]) {
        Stack<Integer> s = new Stack<>();
        int nextGreater[] = new int[arr.length];
        for (int i = arr.length - 1; i >= 0; i--) {
            while (!s.isEmpty() && arr[s.peek()] <= arr[i]) {
                s.pop();
            }
            if (s.isEmpty()) {
                nextGreater[i] = -1;
            } else {
                nextGreater[i] = arr[s.peek()];
            }
            s.push(i);
        }

        for (int i = 0; i < nextGreater.length; i++) {
            System.out.print(nextGreater[i] + " ");
        }
        System.out.println();
    }

    private static int searchUtil(int arr[], int tar, int si, int ei) {
        if (si > ei) {
            return -1;
        }
        int mid = si + (ei - si) / 2;
        if (arr[mid] == tar) {
            return mid;
        }
        if (arr[si] <= arr[mid]) {
            if (arr[si] <= tar && tar <= arr[mid]) {
                return searchUtil(arr, tar, si, mid - 1);
            } else {
                return searchUtil(arr, tar, mid + 1, ei);
            }
        } else {
            if (arr[mid] <= tar && tar <= arr[ei]) {
                return searchUtil(arr, tar, mid + 1, ei);
            } else {
                return searchUtil(arr, tar, si, mid - 1);
            }
        }
    }

    public static int search(int arr[], int target) {
        return searchUtil(arr, target, 0, arr.length - 1);
    }

    public static void subset(String str, int i, StringBuilder ans) {
        if (i == str.length()) {
            System.out.println(ans);
            return;
        }
        subset(str, i + 1, ans.append(str.charAt(i)));
        ans.deleteCharAt(ans.length() - 1);
        subset(str, i + 1, ans);
    }

    public static void main(String[] args) {

        // Q1. Find the second largest element in an array.
        // Example: arr = {10, 5, 20, 8, 15}
        // Output: 15
        int arr1[] = { 10, 5, 20, 8, 15 };
        System.out.println(secondLargest(arr1));

        // Q2. Check whether a given string is a palindrome using recursion.
        // Example: str = "madam"
        // Output: true
        String str1 = "madam";
        System.out.println(isPalindrome(str1, 0, str1.length()));

        // Q3. Find the next greater element for every element in an array
        // using Stack.
        // Example: arr = {6, 8, 0, 1, 3}
        // Output: {8, -1, 1, 3, -1}
        int arr2[] = { 6, 8, 0, 1, 3 };
        nextGreater(arr2);

        // Q4. Search for an element in a rotated sorted array.
        // Example: arr = {4, 5, 6, 7, 0, 1, 2}
        // target = 0
        // Output: 4 (index)
        int arr3[] = { 4, 5, 6, 7, 0, 1, 2 };
        System.out.println(search(arr3, 0));

        // Q5. Find all subsets of a given string using backtracking.
        // Example: str = "abc"
        // Output: "", "a", "b", "c", "ab", "ac", "bc", "abc"
        String str2 = "abc";
        subset(str2, 0, new StringBuilder(""));

    }
}

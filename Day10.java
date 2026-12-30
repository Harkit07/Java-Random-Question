
import java.util.Stack;

public class Day10 {
    // Q1. Find the maximum subarray sum using Kadane's Algorithm.
    public static int maxSubarraySum(int arr[]) {
        int ms = Integer.MIN_VALUE;
        int cs = 0;
        for (int i = 0; i < arr.length; i++) {
            cs += arr[i];
            ms = Math.max(ms, cs);
            if (cs < 0) {
                cs = 0;
            }
        }
        return ms;
    }

    // Q2. Find the first occurrence of an element using recursion.
    public static int firstOccurrence(int arr[], int key, int i) {
        if (i == arr.length) {
            return -1;
        }
        if (arr[i] == key) {
            return i;
        }
        return firstOccurrence(arr, key, i + 1);
    }

    private static int searchUtil(int arr[], int target, int si, int ei) {
        if (si > ei) {
            return -1;
        }
        int mid = si + (ei - si) / 2;
        if (arr[mid] == target) {
            return mid;
        }
        if (arr[si] <= arr[mid]) {
            if (arr[si] <= target && target <= arr[mid]) {
                return searchUtil(arr, target, si, mid - 1);
            } else {
                return searchUtil(arr, target, mid + 1, ei);
            }
        } else {
            if (arr[mid] <= target && target <= arr[ei]) {
                return searchUtil(arr, target, mid + 1, ei);
            } else {
                return searchUtil(arr, target, si, mid - 1);
            }
        }
    }

    // Q3. Search for an element in a rotated sorted array.
    public static int search(int arr[], int target) {
        return searchUtil(arr, target, 0, arr.length - 1);
    }

    // Q4. Find the next greater element for every array element using Stack.
    public static void nextGreaterElement(int arr[]) {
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

    // Q5. Print all subsets of a given string using backtracking.
    public static void findSubsets(String str, String ans, int i) {
        if (i == str.length()) {
            System.out.println(ans);
            return;
        }
        findSubsets(str, ans + str.charAt(i), i + 1);
        findSubsets(str, ans, i + 1);
    }

    public static void main(String args[]) {

        // Q1
        int arr1[] = { 2, -3, 4, -1, -2, 1, 5, -3 };
        System.out.println(maxSubarraySum(arr1));

        // Q2
        int arr2[] = { 4, 2, 7, 2, 9, 2 };
        System.out.println(firstOccurrence(arr2, 2, 0));

        // Q3
        int arr3[] = { 4, 5, 6, 7, 0, 1, 2 };
        System.out.println(search(arr3, 0));

        // Q4
        int arr4[] = { 6, 8, 0, 1, 3 };
        nextGreaterElement(arr4);

        // Q5
        String str = "abc";
        findSubsets(str, "", 0);
    }
}

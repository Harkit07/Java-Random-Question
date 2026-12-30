public class Day10 {
    // Q1. Find the maximum subarray sum using Kadane's Algorithm.
    public static int maxSubarraySum(int arr[]) {

    }

    // Q2. Find the first occurrence of an element using recursion.
    // public static int firstOccurrence(int arr[], int key, int i) {

    // }

    // Q3. Search for an element in a rotated sorted array.
    // public static int search(int arr[], int target) {

    // }

    // Q4. Find the next greater element for every array element using Stack.
    public static void nextGreaterElement(int arr[]) {

    }

    // Q5. Print all subsets of a given string using backtracking.
    public static void findSubsets(String str, String ans, int i) {

    }

    public static void main(String args[]) {

        // Q1
        int arr1[] = { 2, -3, 4, -1, -2, 1, 5, -3 };
        System.out.println(maxSubarraySum(arr1));

        // Q2
        int arr2[] = { 4, 2, 7, 2, 9, 2 };
        // System.out.println(firstOccurrence(arr2, 2, 0));

        // Q3
        int arr3[] = { 4, 5, 6, 7, 0, 1, 2 };
        // System.out.println(search(arr3, 0));

        // Q4
        int arr4[] = { 6, 8, 0, 1, 3 };
        nextGreaterElement(arr4);

        // Q5
        String str = "abc";
        findSubsets(str, "", 0);
    }
}

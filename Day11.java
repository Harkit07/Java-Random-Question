public class Day11 {
    public static int secondLargest(int arr[]) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            secondLargest = largest;
            largest = Math.max(largest, arr[i]);
            if (secondLargest != largest && secondLargest >= arr[i]) {
                secondLargest = arr[i];
            }
        }
        return secondLargest;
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

        // Q3. Find the next greater element for every element in an array
        // using Stack.
        // Example: arr = {6, 8, 0, 1, 3}
        // Output: {8, -1, 1, 3, -1}

        // Q4. Search for an element in a rotated sorted array.
        // Example: arr = {4, 5, 6, 7, 0, 1, 2}
        // target = 0
        // Output: 4 (index)

        // Q5. Find all subsets of a given string using backtracking.
        // Example: str = "abc"
        // Output: "", "a", "b", "c", "ab", "ac", "bc", "abc"

    }
}

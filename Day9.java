import java.util.*;

public class Day9 {

    // Q1. Find the second-largest element in an array.
    // public static int secondLargest(int arr[]) {

    // }

    // Q2. Find the sum of digits using recursion.
    // public static int sumOfDigits(int n) {

    // }

    // Q3. Check whether two strings are anagrams.
    // public static boolean isAnagram(String str1, String str2) {

    // }

    // Q4. Find the middle node of a linked list.
    // static class Node {
    // int data;
    // Node next;

    // Node(int data) {
    // this.data = data;
    // this.next = null;
    // }
    // }

    // public static Node findMiddle(Node head) {

    // }

    // Q5. Check valid parentheses using a stack.
    // public static boolean isValidParentheses(String str) {

    // }

    public static void main(String args[]) {

        // Q1
        int arr[] = { 10, 5, 20, 8, 15 };
        // System.out.println(secondLargest(arr));

        // Q2
        int n = 12345;
        // System.out.println(sumOfDigits(n));

        // Q3
        String str1 = "listen";
        String str2 = "silent";
        // System.out.println(isAnagram(str1, str2));

        // Q4
        // Node head = new Node(10);
        // head.next = new Node(20);
        // head.next.next = new Node(30);
        // head.next.next.next = new Node(40);
        // head.next.next.next.next = new Node(50);

        // Node middle = findMiddle(head);
        // System.out.println(middle.data);

        // Q5
        String str = "{[()]}";
        // System.out.println(isValidParentheses(str));
    }
}
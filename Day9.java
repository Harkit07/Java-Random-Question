import java.util.HashMap;
import java.util.Stack;

public class Day9 {

    // Q1. Find the second-largest element in an array.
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

    // Q2. Find the sum of digits using recursion.
    public static int sumOfDigits(int n) {
        if (n == 0) {
            return 0;
        }

        return (n % 10) + sumOfDigits(n / 10);
    }

    // Q3. Check whether two strings are anagrams.
    public static boolean isAnagram(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < str1.length(); i++) {
            char ch = str1.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for (int i = 0; i < str2.length(); i++) {
            char ch = str2.charAt(i);
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) - 1);
                if (map.get(ch) == 0) {
                    map.remove(ch);
                }
            } else {
                return false;
            }
        }
        return map.isEmpty();
    }

    // Q4. Find the middle node of a linked list.
    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node findMiddle(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // Q5. Check valid parentheses using a stack.
    public static boolean isValidParentheses(String str) {
        Stack<Character> s = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                s.push(ch);
            } else {
                if (s.isEmpty()) {
                    return false;
                }
                if (s.peek() == '(' && ch == ')' ||
                        s.peek() == '[' && ch == ']' ||
                        s.peek() == '{' && ch == '}') {
                    s.pop();
                } else {
                    return false;
                }
            }
        }
        return s.isEmpty();
    }

    public static void main(String args[]) {

        // Q1
        int arr[] = { 10, 5, 20, 8, 15 };
        System.out.println(secondLargest(arr));

        // Q2
        int n = 12345;
        System.out.println(sumOfDigits(n));

        // Q3
        String str1 = "listen";
        String str2 = "silent";
        System.out.println(isAnagram(str1, str2));

        // Q4
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        head.next.next.next.next = new Node(50);

        Node middle = findMiddle(head);
        System.out.println(middle.data);

        // Q5
        String str = "{[()]}";
        System.out.println(isValidParentheses(str));
    }
}
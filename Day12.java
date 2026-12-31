import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Queue;

public class Day12 {

    static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node reverseLL(Node head) {
        Node prev = null;
        Node curr = head;
        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    public static int maxWater(int arr[]) {
        int rp = 0;
        int lp = arr.length - 1;
        int maxWater = 0;
        while (rp < lp) {
            int height = Math.min(arr[rp], arr[lp]);
            int width = lp - rp;
            int storeWater = width * height;
            maxWater = Math.max(maxWater, storeWater);
            if (arr[rp] > arr[lp]) {
                lp--;
            } else {
                rp++;
            }
        }
        return maxWater;
    }

    public static void nonRepeating(String str) {
        Queue<Character> q = new LinkedList<>();
        int freq[] = new int[26];
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            q.add(ch);
            freq[ch - 'a']++;
            while (!q.isEmpty() && freq[q.peek() - 'a'] > 1) {
                q.remove();
            }
            if (q.isEmpty()) {
                System.out.print(-1 + " ");
            } else {
                System.out.print(q.peek() + " ");
            }
        }
        System.out.println();
    }

    public static int climbStair(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return climbStair(n - 1) + climbStair(n - 2);
    }

    public static void countCoin(Integer coins[], int amount) {
        Arrays.sort(coins, Comparator.reverseOrder());
        int count = 0;
        ArrayList<Integer> list = new ArrayList<>();
        for (int coin : coins) {
            if (amount >= coin) {
                while (amount >= coin) {
                    count++;
                    list.add(coin);
                    amount -= coin;
                }
            }
        }
        System.out.println("Total coin =" + count);
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Q1. Find the maximum water that can be stored between two
        // bars using the two-pointer approach.
        // Example: arr = {1, 8, 6, 2, 5, 4, 8, 3, 7}
        // Output: 49
        int arr[] = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };
        System.out.println(maxWater(arr));

        // Q2. Reverse a linked list.
        // Example: 1 -> 2 -> 3 -> 4 -> 5
        // Output: 5 -> 4 -> 3 -> 2 -> 1
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);
        Node temp = reverseLL(head);
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");

        // Q3. Find the first non-repeating character in a stream.
        // Example: "aabccxb"
        // Output: a -1 b b b b x
        String str1 = "aabccxb";
        nonRepeating(str1);

        // Q4. Find the number of ways to reach the nth stair
        // when you can climb either 1 or 2 stairs at a time.
        // Example: n = 4
        // Output: 5
        System.out.println(climbStair(4));

        // Q5. Find the minimum number of coins required to make
        // a given amount using the greedy approach.
        // Example: coins = {1, 2, 5, 10, 20, 50}
        // amount = 93
        // Output: 5 coins (50 + 20 + 20 + 2 + 1)
        Integer coins[] = { 1, 2, 5, 10, 20, 50 };
        int amount = 93;
        countCoin(coins, amount);

    }
}

public class Day5 {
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

    public static void primeInRange(int start, int end) {
        for (int i = start; i <= end; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public static int kadanAlgorithm(int arr[]) {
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

    public static String strCompress(String str) {
        StringBuilder sb = new StringBuilder("");
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int count = 1;
            while (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
                count++;
                i++;
            }
            sb.append(ch);
            if (count > 1) {
                sb.append(count);
            }
        }
        return sb.toString();
    }

    public static int countSetBits(int n) {
        int count = 0;
        while (n > 0) {
            if ((n & 1) != 0) {
                count++;
            }
            n >>= 1;
        }
        return count;
    }

    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node removeNthNodeFromEnd(Node head, int n) {
        int size = 0;
        Node temp = head;
        while (temp != null) {
            temp = temp.next;
            size++;
        }
        if (n == size) {
            return head.next;
        }
        Node prev = head;
        for (int i = 0; i < size - n - 1; i++) {
            prev = prev.next;
        }
        prev.next = prev.next.next;
        return head;
    }

    public static void printLL(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {

        // Q1. Print all prime numbers between start and end.
        // Example: start = 10, end = 30 -> 11 13 17 19 23 29
        primeInRange(10, 30);

        // Q2. Find the maximum subarray sum in O(n).
        // Example: {-2, -3, 4, -1, -2, 1, 5, -3} -> 7
        int arr1[] = { -2, -3, 4, -1, -2, 1, 5, -3 };
        System.out.println(kadanAlgorithm(arr1));

        // Q3. Compress a string using StringBuilder.
        // Example: "aaabccdddd" -> "a3bc2d4"
        String str = "aaabccdddd";
        System.out.println(strCompress(str));

        // Q4. Count the set bits in a non-negative integer.
        // Example: 29 -> 4
        int num = 29;
        System.out.println(countSetBits(num));

        // Q5. Remove the nth node from the end of a linked list.
        // Example: 1 2 3 4 5, n = 2 -> 1 2 3 5
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);
        printLL(head);
        removeNthNodeFromEnd(head, 2);
        printLL(head);

    }
}

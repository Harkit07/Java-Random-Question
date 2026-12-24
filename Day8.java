
public class Day8 {

    public static int buyAndSellStock(int prices[]) {
        int maxProfit = 0;
        int buyPrice = Integer.MAX_VALUE;
        for (int i = 0; i < prices.length; i++) {
            if (prices[i] > buyPrice) {
                int profit = prices[i] - buyPrice;
                maxProfit = Math.max(maxProfit, profit);
            } else {
                buyPrice = prices[i];
            }
        }
        return maxProfit;
    }

    public static void spiralMatrix(int matrix[][]) {
        int startRow = 0;
        int startCol = 0;
        int endRow = matrix.length - 1;
        int endCol = matrix[0].length - 1;
        while (startRow <= endRow && startCol <= endCol) {
            for (int i = startCol; i <= endCol; i++) {
                System.out.print(matrix[startRow][i] + " ");
            }

            for (int i = startRow + 1; i <= endRow; i++) {
                System.out.print(matrix[i][endCol] + " ");
            }

            for (int i = endCol - 1; i >= startCol; i--) {
                if (startRow == endRow) {
                    break;
                }
                System.out.print(matrix[endRow][i] + " ");
            }

            for (int i = endRow - 1; i >= startRow + 1; i--) {
                if (startCol == endCol) {
                    break;
                }
                System.out.print(matrix[i][startCol] + " ");
            }
            startRow++;
            startCol++;
            endRow--;
            endCol--;
        }
        System.out.println();
    }

    private static void merge(int arr[], int si, int mid, int ei) {
        int temp[] = new int[ei - si + 1];
        int i = si;
        int j = mid + 1;
        int k = 0;
        while (i <= mid && j <= ei) {
            if (arr[i] > arr[j]) {
                temp[k++] = arr[j++];
            } else {
                temp[k++] = arr[i++];
            }
        }
        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        while (j <= ei) {
            temp[k++] = arr[j++];
        }

        for (i = si, k = 0; k < temp.length; i++, k++) {
            arr[i] = temp[k];
        }
    }

    public static void mergeSort(int arr[], int si, int ei) {
        if (si >= ei) {
            return;
        }
        int mid = si + (ei - si) / 2;
        mergeSort(arr, si, mid);
        mergeSort(arr, mid + 1, ei);
        merge(arr, si, mid, ei);
    }

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void printSubSet(String str, int i, StringBuilder ans) {
        if (i == str.length()) {
            System.out.print(ans + " ");
            return;
        }
        char ch = str.charAt(i);
        printSubSet(str, i + 1, ans.append(ch));
        ans.deleteCharAt(ans.length() - 1);
        printSubSet(str, i + 1, ans);
    }

    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private static Node findMid(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static boolean isPalindrome(Node head) {
        if (head == null || head.next == null) {
            return true;
        }

        Node mid = findMid(head);
        Node prev = null;
        Node curr = mid;
        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        Node right = prev;
        Node left = head;
        while (right != null) {
            if (left.data != right.data) {
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;
    }

    public static void main(String[] args) {
        // 1. Buy and sell stock (Day 2, Arrays)
        // Given daily stock prices, find the maximum profit from buying once and
        // selling on a later day, in O(n). Return 0 if no profit is possible.
        // Example: {7, 1, 5, 3, 6, 4} → 5
        int prices[] = { 7, 1, 5, 3, 6, 4 };
        System.out.println(buyAndSellStock(prices));

        // 2. Spiral matrix (Day 3, 2D Arrays)
        // Print the elements of an n × m matrix in clockwise spiral order.
        // Example: {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}} → 1 2 3 6 9 8 7 4 5
        int matrix[][] = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        spiralMatrix(matrix);

        // 3. Merge sort (Day 7, Divide & Conquer)
        // Sort an array in ascending order using merge sort, in O(n log n).
        // Example: {6, 3, 9, 5, 2, 8} → 2 3 5 6 8 9
        int arr1[] = { 6, 3, 9, 5, 2, 8 };
        printArr(arr1);
        mergeSort(arr1, 0, arr1.length - 1);
        printArr(arr1);

        // 4. Find subsets (Day 8, Backtracking)
        // Print all subsets of a string with distinct characters using backtracking.
        // The order of the subsets doesn't matter.
        // Example: "abc" → abc, ab, ac, a, bc, b, c, and the empty subset
        String str = "abc";
        printSubSet(str, 0, new StringBuilder(""));
        System.out.println();

        // 5. Palindrome linked list (Day 10, Linked List)
        // Return true if a linked list reads the same forwards and backwards. Aim for
        // O(n) time and O(1) extra space.
        // Example: 1 → 2 → 2 → 1 → true
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(2);
        head.next.next.next = new Node(1);
        System.out.println(isPalindrome(head));

    }

}

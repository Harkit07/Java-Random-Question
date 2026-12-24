public class Days7 {
    public static int trappingRainWater(int height[]) {
        int n = height.length;
        int leftMax[] = new int[n];
        leftMax[0] = height[0];
        for (int i = 1; i < leftMax.length; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], height[i]);
        }

        int rightMax[] = new int[n];
        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);
        }

        int trappedWater = 0;
        for (int i = 0; i < n; i++) {
            int waterLevel = Math.min(leftMax[i], rightMax[i]);
            trappedWater += waterLevel - height[i];
        }
        return trappedWater;
    }

    public static int fastExpo(int a, int n) {
        int ans = 1;
        while (n > 0) {
            if ((n & 1) != 0) {
                ans *= a;
            }
            a *= a;
            n >>= 1;
        }
        return ans;
    }

    public static String removeDuplicate(String str, int i, StringBuilder sb, boolean map[]) {
        if (i == str.length()) {
            return sb.toString();
        }
        char ch = str.charAt(i);
        if (map[ch - 'a'] == true) {
            return removeDuplicate(str, i + 1, sb, map);
        }
        map[ch - 'a'] = true;
        return removeDuplicate(str, i + 1, sb.append(ch), map);
    }

    public static int search(int arr[], int si, int ei, int target) {
        if (si > ei) {
            return -1;
        }
        int mid = si + (ei - si) / 2;
        if (arr[mid] == target) {
            return mid;
        }
        if (arr[si] <= arr[mid]) {
            if (arr[si] <= target && target <= arr[mid]) {
                return search(arr, si, mid - 1, target);
            } else {
                return search(arr, mid + 1, ei, target);
            }
        } else {
            if (arr[mid] <= target && target <= arr[ei]) {
                return search(arr, mid + 1, ei, target);
            } else {
                return search(arr, si, mid - 1, target);
            }
        }
    }

    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static boolean hasCycle(Node head) {
        if (head == null || head.next == null) {
            return false;
        }
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (fast == slow) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {

        // 1. Trapping rainwater
        // Given the heights of bars, each of width 1, find how much water is trapped
        // after rain, in O(n).
        // Example: {4, 2, 0, 6, 3, 2, 5} → 11
        int height[] = { 4, 2, 0, 6, 3, 2, 5 };
        System.out.println(trappingRainWater(height));

        // 2. Fast exponentiation
        // Calculate a raised to the power n in O(log n) using bitwise operators, where
        // n is non-negative.
        // Example: a = 2, n = 10 → 1024
        int a = 2, n = 10;
        System.out.println(fastExpo(a, n));

        // 3. Remove duplicates in a string
        // Using recursion, remove repeated characters from a lowercase string, keeping
        // the first occurrence of each.
        // Example: "appnnacollege" → "apncoleg"
        String str = "appnnacollege";
        int i = 0;
        boolean map[] = new boolean[26];
        System.out.println(removeDuplicate(str, i, new StringBuilder(""), map));

        // 4. Search in a rotated sorted array
        // Find the index of a target in a rotated sorted array of distinct values in
        // O(log n), or return -1 if it's missing.
        // Example: {4, 5, 6, 7, 0, 1, 2}, target = 0 → 4
        int arr1[] = { 4, 5, 6, 7, 0, 1, 2 };
        int target = 0;
        int ei = arr1.length - 1;
        System.out.println(search(arr1, 0, ei, target));

        // 5. Detect a cycle in a linked list
        // Return true if the list has a cycle and false otherwise, using O(1) extra
        // space.
        // Example: 1 → 2 → 3 → 4 → back to 2 → true
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = head.next;
        System.out.println(hasCycle(head));
    }
}

public class BlueQ2 {
    /**
     * Returns which has a higher range: a given linked list or a given tree.
     * The range of a data structure is the difference between its highest
     * value and its lowest value.
     * 
     * Returns "list" if the list has a higher range and "tree" if the tree has
     * a higher range. You can assume there will not be a tie, and neither head
     * nor root will be null.
     * 
     * Example:
     *   List:
     *      7 -> 8 -> -2 -> 9 -> 21
     *   Tree:
     *            12
     *          /    \
     *         6      18
     *        / \    /  
     *       4   8  16  
     *   Expected Answer: "list"
     * 
     * Explanation:
     *   The largest number in the list is 21 and -2 is the smallest.
     *   Thus the range of the list is 21 - -2 = 23
     *   The largest number in the tree is 18, and 4 is the smallest.
     *   Thus the range of the tree is 18 - 4 = 14
     *   23 is bigger than 14, so the list has the bigger range.
     *    
     * 
     * @param head the head of the list
     * @param root the root of the tree
     * @return "list" if the list has a bigger range, "tree" otherwise
     */
    public static String biggerRange(ListNode head, TreeNode root) {
        if (head == null || root == null) {
            return null;
        }
        int listRange = getRange(head);
        int treeRange = getRange(root);
        if (listRange > treeRange) {
            return "list";
        } else {
            return "tree";
        }
    }
    private static int getRange(ListNode head) {
        int min = head.data;
        int max = head.data;
        ListNode current = head.next;
        while (current != null) {
            if (current.data < min) {
                min = current.data;
            }
            if (current.data > max) {
                max = current.data;
            }
            current = current.next;
        }
        return max - min;
    }
    private static int getRange(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int min = getMin(root);
        int max = getMax(root);
        return max - min;
    }
    private static int getMin(TreeNode root) {
        if (root == null) {
            return Integer.MAX_VALUE;
        }
        int leftMin = getMin(root.left);
        int rightMin = getMin(root.right);
        return Math.min(root.data, Math.min(leftMin, rightMin));
    }
    private static int getMax(TreeNode root) {
        if (root == null) {
            return Integer.MIN_VALUE;
        }
        int leftMax = getMax(root.left);
        int rightMax = getMax(root.right);
        return Math.max(root.data, Math.max(leftMax, rightMax));
    }
}
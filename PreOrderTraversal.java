class TreeNode {
    int value;
    TreeNode left, right;
    TreeNode(int value) {
        this.value = value;
        left = right = null;
    }
}

public class PreOrderTraversal {
    static void printTreePreOrder(TreeNode root) {
        if (root != null) {
            System.out.print(root.value + " ");
            printTreePreOrder(root.left);
            printTreePreOrder(root.right);
        }
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(5);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);
        System.out.println("Pre-Order Traversal:");
        printTreePreOrder(root);
        System.out.println();
    }
}

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root != null && p != null && q != null && p.val > q.val) {
            TreeNode temp = p;
            p = q;
            q = temp;
        }
        if (p.val <= root.val && q.val >= root.val) return root;
        if (p.val >= root.val && q.val >= root.val) return lowestCommonAncestor(root.right, p, q);
        else if (p.val <= root.val && q.val <= root.val) return lowestCommonAncestor(root.left, p, q);
        return null;
    }
}
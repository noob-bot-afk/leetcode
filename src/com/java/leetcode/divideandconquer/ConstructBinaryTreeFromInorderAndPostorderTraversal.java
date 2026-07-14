package com.java.leetcode.divideandconquer;

import com.java.leetcode.objects.TreeNode;

import java.util.HashMap;
import java.util.Map;

public class ConstructBinaryTreeFromInorderAndPostorderTraversal {

    int postIndex = 0;
    Map<Integer, Integer> inorderIndexMap = new HashMap<>();

    // O(n）time complexity
    // O(n) space complexity

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int n = inorder.length;
        postIndex = n - 1;

        for (int i = 0; i < n; i++) {
            inorderIndexMap.put(inorder[i], i);
        }

        return build(inorder, postorder, 0, n - 1);
    }


    private TreeNode build(int[] inorder, int[] postorder, int left, int right) {
        if (left > right) return null;

        int rootVal = postorder[postIndex--];

        int inOrderRootIndex = inorderIndexMap.get(rootVal);

        TreeNode root = new TreeNode(rootVal);

        root.right = build(inorder, postorder, inOrderRootIndex + 1, right);
        root.left = build(inorder, postorder, left, inOrderRootIndex - 1);

        return root;
    }


}

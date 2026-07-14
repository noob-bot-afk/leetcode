package com.java.leetcode.divideandconquer;

public class ConstructQuadTree {

    // Definition for a QuadTree node.
    static class Node {
        public boolean val;
        public boolean isLeaf;
        public Node topLeft;
        public Node topRight;
        public Node bottomLeft;
        public Node bottomRight;


        public Node() {
            this.val = false;
            this.isLeaf = false;
            this.topLeft = null;
            this.topRight = null;
            this.bottomLeft = null;
            this.bottomRight = null;
        }

        public Node(boolean val, boolean isLeaf) {
            this.val = val;
            this.isLeaf = isLeaf;
            this.topLeft = null;
            this.topRight = null;
            this.bottomLeft = null;
            this.bottomRight = null;
        }

        public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node bottomRight) {
            this.val = val;
            this.isLeaf = isLeaf;
            this.topLeft = topLeft;
            this.topRight = topRight;
            this.bottomLeft = bottomLeft;
            this.bottomRight = bottomRight;
        }
    }

    public static void main(String[] args) {
        int[][] grid = new int[][]{{0, 1}, {1, 0}};
        construct(grid);
    }


    /**
     *
     * Complexity Analysis
     * <p>
     * Let n be the grid size.
     * <p>
     * Time Complexity
     * <p>
     * For each recursive call, isSame() scans the entire current square. In the worst case (no region is uniform until size 1), the work across all recursion levels is:
     * <p>
     * Level 0: n^2
     * Level 1: 4×(n/2)^2
     * Level 2: 16×(n/4)^2
     * ...
     * Total levels: logn
     * <p>
     * So the total time complexity is:
     * <p>
     * O(n^2logn)
     * <p>
     * Space Complexity
     * <p>
     * The recursion depth is determined by repeatedly halving the side length:
     * <p>
     * n → n/2 -> n/4 ... -> 1
     * <p>
     * so the maximum recursion depth is:
     * <p>
     * O(logn)
     * <p>
     * Ignoring the space required for the output tree itself, the auxiliary space complexity is:
     * <p>
     * O(logn)
     * <p>
     * If the output nodes are counted, the tree can contain O(n^2) nodes in the worst case (when every cell becomes a leaf).
     */
    public static Node construct(int[][] grid) {
        return build(grid, 0, 0, grid.length);
    }

    private static Node build(int[][] grid, int row, int col, int size) {

        if (isSame(grid, row, col, size)) {
            return new Node(grid[row][col] == 1, true);
        }

        int half = size / 2;

        Node topLeft = build(grid, row, col, half);
        Node topRight = build(grid, row, col + half, half);
        Node bottomLeft = build(grid, row + half, col, half);
        Node bottomRight = build(grid, row + half, col + half, half);

        return new Node(
                true,
                false,
                topLeft,
                topRight,
                bottomLeft,
                bottomRight
        );
    }

    private static boolean isSame(int[][] grid, int row, int col, int size) {

        int value = grid[row][col];

        for (int i = row; i < row + size; i++) {
            for (int j = col; j < col + size; j++) {
                if (grid[i][j] != value) {
                    return false;
                }
            }
        }
        return true;
    }

    public static Node construct0(int[][] grid) {
        Node root = new Node(true, false);
        int sum = 0;
        int n = grid.length;

        for (int[] ints : grid) {
            for (int j = 0; j < n; j++) {
                sum += ints[j];
            }
        }

        if (sum == n * n) {
            return new Node(true, true);
        } else if (sum == 0) {
            return new Node(false, true);
        } else {
            int[][] gridTopLeft = new int[n / 2][n / 2];
            int[][] gridTopRight = new int[n / 2][n / 2];
            int[][] gridBottomLeft = new int[n / 2][n / 2];
            int[][] gridBottomRight = new int[n / 2][n / 2];

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (i < n / 2 && j < n / 2) {
                        gridTopLeft[i][j] = grid[i][j];
                    } else if (i >= n / 2 && j < n / 2) {
                        gridTopRight[i - n / 2][j] = grid[i][j];
                    } else if (i < n / 2 && j >= n / 2) {
                        gridBottomLeft[i][j - n / 2] = grid[i][j];
                    } else if (i >= n / 2 && j >= n / 2) {
                        gridBottomRight[i - n / 2][j - n / 2] = grid[i][j];
                    }
                }
            }

            root.topLeft = construct(gridTopLeft);
            root.topRight = construct(gridTopRight);
            root.bottomLeft = construct(gridBottomLeft);
            root.bottomRight = construct(gridBottomRight);
            return root;
        }
    }
}

/*
Question: 1. Spiral Clockwise 3x3 Warehouse Shelf Walk
Scenario

Inside a 3-by-3 square shelf grid ([[1,2,3],[4,5,6],[7,8,9]]), inventory drone Zippy inspects every bin strictly along a clockwise inward spiral—top row left-to-right, right column top-to-bottom, bottom row right-to-left, left column bottom-to-top, then the center cell.

Track top, bottom, left, and right boundaries narrowing inward until every cell has been visited once.
1. Boundary Shrink: Sweep top row (top++), right col (right--), bottom row (bottom--), left col (left++).
2. Output: Print all 9 visited bin numbers in spiral order.
Problem Requirement

Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.

Sample Input
3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]


Sample Output
Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]
*/



	

import java.util.Arrays;

public class SpiralMatrixTraversal {
    public static void main(String[] args) {

        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int top = 0;
        int bottom = 2;
        int left = 0;
        int right = 2;

        int[] result = new int[9];
        int index = 0;

        // Continue until all boundaries cross
        while (top <= bottom && left <= right) {

            // Print the top row from left to right
            for (int i = left; i <= right; i++) {
                result[index++] = matrix[top][i];
            }
            top++;

            // Print the right column from top to bottom
            for (int i = top; i <= bottom; i++) {
                result[index++] = matrix[i][right];
            }
            right--;

            // Print the bottom row from right to left
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result[index++] = matrix[bottom][i];
                }
                bottom--;
            }

            // Print the left column from bottom to top
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result[index++] = matrix[i][left];
                }
                left++;
            }
        }

        System.out.println("Spiral Order: " + Arrays.toString(result));
    }
}


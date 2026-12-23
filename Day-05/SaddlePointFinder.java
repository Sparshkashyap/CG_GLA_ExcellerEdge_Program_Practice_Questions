/*

Question: 3. Terrain Map Saddle-Point Lookout Spotter
Scenario

Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout—a point that is strictly the lowest elevation in its own row AND simultaneously the highest elevation in its own column.

Check each row's minimum value and verify whether that exact cell is also the maximum in its column.
1. Dual Condition: Cell must be minimum in its row and maximum in its column.
2. Output: Print the value and 1-based row/column position.
Problem Requirement

Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.

Sample Input
Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]


Sample Output
Saddle Point: 15 at (Row 3, Col 1)

*/




public class SaddlePointFinder {
    public static void main(String[] args) {

        int[][] matrix = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        int rows = matrix.length;
        int cols = matrix[0].length;

        boolean found = false;

        // Check every row
        for (int i = 0; i < rows; i++) {

            // Find the minimum element in the current row
            int minCol = 0;

            for (int j = 1; j < cols; j++) {
                if (matrix[i][j] < matrix[i][minCol]) {
                    minCol = j;
                }
            }

            // Check whether this element is maximum in its column
            boolean isSaddlePoint = true;

            for (int k = 0; k < rows; k++) {
                if (matrix[k][minCol] > matrix[i][minCol]) {
                    isSaddlePoint = false;
                    break;
                }
            }

            // Print the saddle point if both conditions are true
            if (isSaddlePoint) {
                System.out.println("Saddle Point: " +
                        matrix[i][minCol] +
                        " at (Row " + (i + 1) +
                        ", Col " + (minCol + 1) + ")");

                found = true;
            }
        }

        // Display message if no saddle point exists
        if (!found) {
            System.out.println("No Saddle Point Found");
        }
    }
}

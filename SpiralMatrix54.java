import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix54 {
    //solutin-1 Boundary Traversal t.c o(m * n) s.c o(1)    
    
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        List<Integer> elements = new ArrayList<>();

        int startRow = 0;
        int startCol = 0;

        int endRow = matrix.length - 1;
        int endCol = matrix[0].length - 1;

        while (startRow <= endRow && startCol <= endCol) {

            // Top: Left to Right
            for (int j = startCol; j <= endCol; j++) {
                elements.add(matrix[startRow][j]);
            }

            // Right: Top to Bottom
            for (int i = startRow + 1; i <= endRow; i++) {
                elements.add(matrix[i][endCol]);
            }

            // Bottom: Right to Left
            for (int j = endCol - 1; j >= startCol; j--) {
                if (startRow == endRow) {
                    break;
                }
                elements.add(matrix[endRow][j]);
            }

            // Left: Bottom to Top
            for (int i = endRow - 1; i > startRow; i--) {
                if (startCol == endCol) {
                    break;
                }
                elements.add(matrix[i][startCol]);
            }

            // Move boundaries inward
            startRow++;
            startCol++;
            endRow--;
            endCol--;
        }

        return elements;
    }
}

}

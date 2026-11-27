import java.util.Arrays;
import java.util.stream.IntStream;

public class generateSpiralMatrix {
    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(solution(3)));
    }

    static int[][] solution(int n) {
        
        int[][] ans = new int[n][n];
        int minRow = 0, minColumn = 0, maxRow = n-1, maxColumn = n-1; 
        int idx = 0;
        while (minRow<=maxRow && minColumn<=maxColumn) {
            for (int i = minColumn; i <= maxColumn; i++) {
                ans[minRow][i] = ++idx;
            }
            for (int i = minRow + 1; i <= maxRow; i++) {
                ans[i][maxColumn] = ++idx;
            }
            for (int i = maxColumn - 1; i >= minColumn; i--) {
                ans[maxRow][i] = ++idx;
            }
            for (int i = maxRow - 1; i >= minRow + 1; i--) {
                ans[i][minColumn] = ++idx;
            }
            minRow++;
            minColumn++;
            maxRow--;
            maxColumn--;
            
        }
        return ans;
    }
}

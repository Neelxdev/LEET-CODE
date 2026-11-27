public class search2DMatrix2 {

    public static void main(String[] args) {
        System.out.println(solution(new int[][] {
            {1,3,5,7},{10,11,16,20},{23,30,34,60}       
        }, 7));
    }

    static boolean solution(int[][] mat, int target){
        int row = mat.length, col = mat[0].length;
        int left = 0, right = row*col-1;

        while (left<=right) {
            int mid = left + (right-left)/2;
            int r = mid/col;
            int c = mid%col;

            if(mat[r][c] == target){
                return true;
            }else if(mat[r][c] > target){
                right = mid-1;
            }else{
                left = mid +1;
                
            }
        }
        
        
        return false;
    }
}
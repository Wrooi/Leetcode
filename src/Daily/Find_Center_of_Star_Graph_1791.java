package Daily;

public class Find_Center_of_Star_Graph_1791 {
    class Solution {
        public int findCenter(int[][] A) {
            return A[0][0] == A[1][0] || A[0][0] == A[1][1]
                    ? A[0][0]
                    : A[0][1];
        }
    }
}
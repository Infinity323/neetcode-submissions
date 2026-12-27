class Solution {
        public boolean searchMatrix(int[][] matrix, int target) {
        int lowIndex = 0;
        int highIndex = matrix.length * matrix[0].length - 1;
        while (lowIndex <= highIndex) {
            int midIndex = lowIndex + (highIndex - lowIndex) / 2;
            int i = midIndex / matrix[0].length;
            int j = midIndex % matrix[0].length;
            int middle = matrix[i][j];
            System.out.println(i + " " + j);
            if (target < middle) {
                highIndex = midIndex - 1;
            } else if (target > middle) {
                lowIndex = midIndex + 1;
            } else {
                return true;
            }
        }
        return false;
    }
}

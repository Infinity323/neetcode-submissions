class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int l = 0;
        int r = numbers.length - 1;
        int[] answer = new int[2];
        while (l < r) {
            if (numbers[l] + numbers[r] > target) {
                r--;
                continue;
            }
            if (numbers[l] + numbers[r] < target) {
                l++;
                continue;
            }
            if (numbers[l] + numbers[r] == target) {
                answer[0] = l + 1;
                answer[1] = r + 1;
                break;
            }
        }
        return answer;
    }
}

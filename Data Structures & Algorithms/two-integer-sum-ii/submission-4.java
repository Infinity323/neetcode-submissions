class Solution {
    public int[] twoSum(int[] numbers, int target) {
        // use two pointers and check the sum of the values of the ends.
        // if sum too big, move right pointer, otherwise move left pointer
        int l = 0;
        int r = numbers.length - 1;
        int sum = numbers[l] + numbers[r];
        while (l < r) {
            if (sum > target) {
                r--;
            } else if (sum < target) {
                l++;
            } else {
                break;
            }
            sum = numbers[l] + numbers[r];
        }
        return new int[] { l + 1, r + 1 };
    }
}

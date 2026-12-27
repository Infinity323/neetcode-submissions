class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] products = new int[nums.length];
        for (int i = 0; i < products.length; i++) {
            products[i] = 1;
        }
        int temp = 1;
        for (int i = 1; i < nums.length; i++) {
            temp *= nums[i - 1];
            products[i] *= temp;
        }
        temp = 1;
        for (int i = nums.length - 2; i >= 0; i--) {
            temp *= nums[i + 1];
            products[i] *= temp;
        }
        return products;
    }
}  

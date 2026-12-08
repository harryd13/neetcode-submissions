class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;
        int c = 1;

        for (int i = n - 1; i >= 0; i--) {
            if (digits[i] + c > 9) {
                digits[i] = 0;
                c = 1;
            } else {
                digits[i] = digits[i] + c;
                c = 0;
                break;
            }
        }

        if (c == 1) {
            int[] ans = new int[n + 1];
            ans[0] = 1;
            return ans;
        }

        return digits;
    }
}

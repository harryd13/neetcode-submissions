class Solution {
    public String multiply(String num1, String num2) {

        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }

        int m = num1.length();
        int n = num2.length();

        int[] result = new int[m + n];

        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {

                int mul = (num1.charAt(i) - '0')
                        * (num2.charAt(j) - '0');

                int digitIndex = i + j + 1;
                int carryIndex = i + j;

                int sum = mul + result[digitIndex];

                result[digitIndex] = sum % 10;
                result[carryIndex] += sum / 10;
            }
        }

        StringBuilder ans = new StringBuilder();

        for (int digit : result) {
            if (ans.length() == 0 && digit == 0) {
                continue;
            }

            ans.append(digit);
        }

        return ans.toString();
    }
}
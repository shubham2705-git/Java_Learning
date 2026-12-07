package StringZeroToHero;

public class MultiplyStrings {
        public static String multiply(String num1, String num2) {
            if(num1.equals("0") || num2.equals("0")) {
                return "0";
            }
            int m = num1.length();
            int n = num2.length();
            int[] res = new int[m + n];
            for(int i = m - 1; i >= 0; i--) {
                for(int j = n - 1; j >= 0; j--) {
                    int d1 = num1.charAt(i) - '0';
                    int d2 = num2.charAt(j) - '0';
                    int mul = d1 * d2;
                    int sum = mul + res[i + j + 1];
                    res[i + j + 1] = sum % 10;
                    res[i + j] = res[i + j] + sum / 10;
                }
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while(i < res.length && res[i] == 0) {
                i++;
            }
            while(i < res.length) {
                sb.append(res[i]);
                i++;
            }
            return sb.toString();
        }
    public static void main(String[] args) {
        String s1 = "123";
        String s2 = "456";
        System.out.println(multiply(s1,s2));
    }
}

package StringZeroToHero;

public class ReverseFirstKCharOf2K {
        public static StringBuilder reverse(String s, int k) {

            StringBuilder sb = new StringBuilder(s);

            int start = 0;
            int end = Math.min(k - 1, sb.length() - 1);

            while (start < end) {

                char temp = sb.charAt(start);

                sb.setCharAt(start, sb.charAt(end));
                sb.setCharAt(end, temp);

                start++;
                end--;
            }

            return sb;
        }
        public static String reverseStr(String s, int k) {
            StringBuilder sb = new StringBuilder();
            String ans = "";
            int remaining = s.length() - s.length() % k;
            int count = 0;
            for (int i = 0; i < s.length(); i++) {
                if (count < 2 * k) {
                    sb.append(s.charAt(i));
                    count++;
                } else {
                    sb = reverse(sb.toString(), k);
                    ans += sb.toString();
                    sb = new StringBuilder();
                    sb.append(s.charAt(i));
                    count = 1;
                }
            }
            ans = ans + reverse(sb.toString(), k);
            return ans;
        }
    public static void main(String[] args) {
        String str ="abcdefg";
        int k = 2;
        System.out.println(reverseStr(str,k));
    }
}

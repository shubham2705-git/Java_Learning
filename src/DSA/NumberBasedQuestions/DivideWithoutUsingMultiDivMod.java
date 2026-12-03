package NumberBasedQuestions;

public class DivideWithoutUsingMultiDivMod {
    public static int divide(int dividend, int divisor){
        if(dividend == Integer.MIN_VALUE && divisor == -1){
            return Integer.MAX_VALUE;
        }
        long dvd = Math.abs((long) dividend);
        long dvs = Math.abs((long) divisor);
        int sign = (dividend < 0) == (divisor < 0) ? 1 : -1;

//        int sign = 1;
//        if((dividend < 0 && divisor > 0) ||
//                (dividend > 0 && divisor < 0)){
//            sign = -1;
//        }
        long ans = 0;

        while(dvd >= dvs){
            long temp = dvs;
            long count = 1;

            while(dvd >= (temp<<1)){
                temp = temp << 1;
                count = count << 1;
            }
            dvd = dvd - temp;
            ans = ans + count;
        }
        if(sign == -1){
            return (int) -ans;
        }
        return (int)ans;
    }
    public static void main(String[] args) {
        int dividend = -10;
        int divisor = 3;
        System.out.println(divide(dividend,divisor));
    }
}

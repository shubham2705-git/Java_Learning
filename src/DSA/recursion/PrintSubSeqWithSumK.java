package recursion;

import java.util.ArrayList;
import java.util.List;

public class PrintSubSeqWithSumK {
    public static void print(int index, int[] arr, List<Integer> list, int sum){
        if(sum == 9){
            System.out.println(list);
            sum = 0;
        }
        if(index == arr.length) {
             return;
        }
        list.add(arr[index]);
        sum += arr[index];
        print(index+1, arr, list, sum);
        sum -= list.get(list.size()-1);
        list.remove(list.size()-1);
        print(index+1, arr, list, sum);
    }
    public static void main(String[] args) {
        int[] arr = {3,1,2,6};
        print(0, arr, new ArrayList<>(), 0);
    }
}

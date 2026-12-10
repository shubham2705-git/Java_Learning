package recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PrintSubsequenceOfArray {
    public static void print(int index, int[] arr, List<Integer> list){
        if(index == arr.length){
            System.out.println(list);
            return;
        }
        list.add(arr[index]);
        print(index+1, arr, list);
        list.remove(list.size()-1);
        print(index+1, arr, list);
    }
    public static void main(String[] args) {
        int[] arr = {3,1,2};
        print(0, arr, new ArrayList<>());
    }
}

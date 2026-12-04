package ArrayHardLevel;

public class FirstMissingPositiveNumber {
    public static int find(int[] nums){
        int i = 0;
        while(i < nums.length){
            int correctIndex = nums[i]-1;
            if(nums[i]>0 && nums[i]<=nums.length && nums[i]!=nums[correctIndex]){

                int temp = nums[i];
                nums[i] = nums[correctIndex];
                nums[correctIndex] = temp;
            }else{
                i++;
            }
        }
        for(int j=0;j<nums.length;j++){
            if(nums[j]!=j+1){
                return j+1;
            }
        }
        return nums.length+1;
    }
    public static void main(String[] args) {
        int[] arr = {7,8,9,11,12};
        System.out.println(find(arr));
    }
}

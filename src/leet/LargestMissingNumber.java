package leet;

public class LargestMissingNumber {
    public static int largestInteger(int[] nums, int k) {
        int largestMissingNumber = -1;
        if(k > nums.length){
            return largestMissingNumber;
        }else{
            for(int i = 0; i < nums.length; i++){
                int flag = 0;
                for(int j = 0; j < nums.length; j++){
                    if(i != j){
                        if(nums[i] == nums[j]){
                            flag = flag + 1;
                        }
                    }
                }
                if(flag == 0 && nums[i] > largestMissingNumber){
                    largestMissingNumber = nums[i];
                }

            }
            return largestMissingNumber;
        }
    }

    public static void main(String[] args) {
            int[] numArr = {3,9,2,1,7};
        System.out.println(largestInteger(numArr, 3));
    }
}

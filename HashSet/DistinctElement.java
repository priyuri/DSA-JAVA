package HashSet;

import java.util.HashSet;

public class DistinctElement {
    public static int getDistinctNum(int[] nums){
        HashSet<Integer> hs = new HashSet<>();
        for(int i=0; i<nums.length; i++){
            hs.add(nums[i]);
        }
        return hs.size();

    }
    public static void main(String[] args) {
        int[] nums = {4,3,2,5,6,7,3,4,2,1,1,9};
        System.out.println(getDistinctNum(nums));

    }
}

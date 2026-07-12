public class GPTCloneBench  {

public int[] zeroFront(int[] nums)  {
	
    if (nums == null) return null;
		
    for (int i = nums.length-1, j = nums.length-1;
		 i >= 0;
		 i--)
        if (nums[i] != 0) nums[j--] = nums[i];
		
    for (int i = 0;
		 i < zerosPos;
		 i++) nums[i] = 0;
		
    return nums;
		

	}


}
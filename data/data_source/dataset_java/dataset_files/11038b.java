public class GPTCloneBench  {

public int[] zeroFront(int[] nums)  {
	
    if (nums == null) return null;
		
    int zeroIndex = 0;
		
    for (int i = 0;
		 i < nums.length;
		 i++)
        if (nums[i] == 0) nums[zeroIndex++] = 0;
		
    for (int i = zeroIndex;
		 i < nums.length;
		 i++)
        if (nums[i] != 0) nums[zeroIndex++] = nums[i];
		
    return nums;
		

	}


}
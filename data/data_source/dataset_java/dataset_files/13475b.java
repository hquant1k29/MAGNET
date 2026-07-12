public class GPTCloneBench  {

public int[] zeroFront(int[] nums)  {
	
    if (nums == null) return null;
		
    int[] res = new int[nums.length];
		
    int count = 0;
		
    for (int i : nums) 
        if (i == 0) count++;
		
    for (int i = 0;
		 i < nums.length;
		 i++) 
        res[i] = (i < count) ? 0 : nums[i-count];
		
    return res;
		

	}


}
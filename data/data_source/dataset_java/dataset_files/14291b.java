public class GPTCloneBench  {

public int[] rotate(int[] nums, int k)  {
	
    int len = nums.length;
		
    int[] copy = Arrays.copyOf(nums, len);
		
    k %= len;
		
    for (int i = 0;
		 i < len;
		 i++)  {
		
        nums[(i + k) % len] = copy[i];
			
    
		}
    return nums;
		

	}


}
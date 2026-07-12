public class GPTCloneBench  {

public int[] zeroFront(int[] nums)  {
	
    int count = 0;
		
    for (int i = 0;
		 i < nums.length;
		 i++)  {
		
        if (nums[i] != 0)  {
			
            count++;
				
        
			} else  {
			
            System.arraycopy(nums, i + 1, nums, i, count);
				
            nums[i - count] = 0;
				
        
			}
    
		}
    return nums;
		

	}


}
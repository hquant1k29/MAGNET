public class GPTCloneBench  {

public int[] zeroFront(int[] nums)  {
	
    int nextZero = 0;
		
    for (int i = 0;
		 i < nums.length;
		 i++)  {
		
        if (nums[i] == 0)  {
			
            int temp = nums[i];
				
            nums[i] = nums[nextZero];
				
            nums[nextZero] = temp;
				
            nextZero++;
				
        
			}
    
		}
    return nums;
		

	}


}
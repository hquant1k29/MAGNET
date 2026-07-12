public class GPTCloneBench  {

public int[] zeroFront(int[] nums)  {
	
    if (nums != null)  {
		
        int index = 0;
			
        for (int i = 0;
			 i < nums.length;
			 i++)  {
			
            if (nums[i] == 0)  {
				
                nums[i] = nums[index];
					
                nums[index] = 0;
					
                index++;
					
            
				}
        
			}
    
		}
    return nums;
		

	}


}
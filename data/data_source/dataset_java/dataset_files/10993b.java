public class GPTCloneBench  {

public int[] zeroFront(int[] nums)  {
	
    if (nums != null)  {
		
        int zeroesPos = 0;
			
        for (int i = 0;
			 i < nums.length;
			 i++)  {
			
            if (nums[i] == 0)  {
				
                int temp = nums[i];
					
                nums[i] = nums[zeroesPos];
					
                nums[zeroesPos] = temp;
					
                zeroesPos++;
					
            
				}
        
			}
    
		}
    return nums;
		

	}


}
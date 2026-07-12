public class GPTCloneBench  {

 public boolean haveThree(int[] nums)  {
	
    int count = 0;
		
    boolean lastValue = false;
		
    for (int i = 0;
		 i < nums.length;
		 i++)  {
		
        if (nums[i] == 3)  {
			
            if (lastValue)  {
				
                return false;
					
            
				}
            lastValue = true;
				
            count++;
				
        
			} else  {
			
            lastValue = false;
				
        
			}
    
		}
    return count == 3;
		

	}


}
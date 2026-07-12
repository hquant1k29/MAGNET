public class GPTCloneBench  {

 public boolean haveThree(int[] nums)  {
	
    int threeAmount = 0;
		
    boolean isLastThree = false;
		
    for (int i = 0;
		 i < nums.length;
		 i++)  {
		
        if (nums[i] == 3)  {
			
            if (isLastThree == true)  {
				
                return false;
					
            
				} else  {
				
                threeAmount++;
					
                isLastThree = true;
					
            
				}
        
			} else  {
			
            isLastThree = false;
				
        
			}
    
		}
    return threeAmount == 3;
		

	}


}
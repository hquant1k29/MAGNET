public class GPTCloneBench  {

  public int [] zeroFront (int [] nums)  {
	
    if (nums == null)  {
		
        return null;
			 
    
		}
    int [] result = new int [nums.length];
		
    int frontIndex = 0;
		
    for (int i = 0;
		 i < nums.length;
		 i++)  {
		
        if (nums[i] == 0)  {
			
            result[frontIndex++] = 0;
				
        
			}
    
		}
    int j = frontIndex;
		
    for (int i = 0;
		 i < nums.length;
		 i++)  {
		
        if (nums[i] != 0)  {
			
            result[j] = nums[i];
				
            j++;
				
        
			}
    
		}
    return result;
		 

	}


}
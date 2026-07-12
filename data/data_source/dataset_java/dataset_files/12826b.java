public class GPTCloneBench  {

 public int [] zeroFront (int [] nums)  {
	
    if (nums == null)  {
		
        return null;
			
    
		}
    int [] result = new int [nums.length];
		
    int beginIndex = 0;
		 
    for (int i = 0;
		 i < nums.length;
		 i++)  {
		
        if (nums[i] == 0)  {
			
            result[beginIndex++] = 0;
				
        
			}
    
		}
    for (int i = 0;
		 i < nums.length;
		 i++)  {
		
        if (nums[i] != 0)  {
			
            result[beginIndex++] = nums[i];
				
        
			}
    
		}
    return result;
		

	}


}
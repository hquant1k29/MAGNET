public class GPTCloneBench  {

 public int [] zeroFront (int [] nums)  {
	
    if (nums == null || nums.length == 0)  {
		
        return null;
			
    
		}
    int[] result = new int[nums.length];
		
    int zerosIndex = 0;
		
    for (int i = 0;
		 i < nums.length;
		 i++)  {
		
        if (nums[i] == 0)  {
			
            result[zerosIndex] = 0;
				
            zerosIndex++;
				
        
			} 
    
		}
    int j = zerosIndex;
		
    for (int i = 0;
		 i < nums.length;
		 i++)  {
		
        if (nums[i] != 0)  {
			
            result[j] = nums[i];
				
            j++;
				
        
			}
    
		}    return result;
		

	}


}
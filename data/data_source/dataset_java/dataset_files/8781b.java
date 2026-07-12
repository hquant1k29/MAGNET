public class GPTCloneBench  {

 public int [] zeroFront (int [] nums)  {
	
    if (nums == null)  {
		
        return null;
			 
    
		}
    int [] result = new int [nums.length];
		 
    int zerosPosition = 0;
		 
    for (int i = 0;
		 i < nums.length;
		 i++)  {
		 
       if (nums[i] == 0)  {
			
           result[zerosPosition] = 0;
				
           zerosPosition++;
				 
       
			} 
    
		}
    for (int i = 0;
		 i < nums.length;
		 i++)  {
		
        if (nums[i] != 0)  {
			
            result[zerosPosition] = nums[i];
				
            zerosPosition++;
				
        
			}
    
		}
    return result;
		 

	}


}
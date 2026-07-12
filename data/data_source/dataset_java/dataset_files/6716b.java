public class GPTCloneBench  {

 public int [] zeroFront(int [] nums)  {
	
    if (nums == null)  {
		
        return null;
			
    
		}
    int [] result = new int [nums.length];
		
    int zeroIndex = 0;
		
    for (int i = 0;
		 i < nums.length;
		 ++ i)  {
		
        if (nums[i] == 0)  {
			
            result[zeroIndex] = 0;
				
            zeroIndex++;
				
        
			}
    
		}
    for (int j = 0;
		 j < nums.length;
		 j++)  {
		
        if (nums[j] != 0)  {
			
            result[zeroIndex] = nums[j];
				
            zeroIndex++;
				
        
			}
    
		}
    return result;
		

	}


}
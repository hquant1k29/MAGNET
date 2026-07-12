public class GPTCloneBench  {

 public int [] zeroFront(int [] nums)  {
	
    if (nums == null)  {
		
        return null;
			
    
		}
    int [] result = new int [nums.length];
		
    int zeroesCount = 0;
		    for(int i=0;
		i<nums.length;
		i++)  {
		
        if(nums[i] == 0)  {
			
            zeroesCount++;
				
        
			}
    
		}    int index = 0;
		
    while (zeroesCount > 0)  {
		
        result[index] = 0;
			
        index++;
			
        zeroesCount--;
			
    
		}    for(int i=0;
		i<nums.length;
		i++)  {
		
        if(nums[i] != 0)  {
			
            result[index] = nums[i];
				
            index++;
				
        
			}
    
		}    return result;
		

	}


}
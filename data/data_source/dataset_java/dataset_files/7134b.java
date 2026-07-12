public class GPTCloneBench  {

 public int [] zeroFront(int [] nums)  {
	
    if (nums == null)  {
		
        return null;
			
    
		}
    int [] result = new int [nums.length];
		
    int zeroesPos = 0;
		    for (int i = 0;
		 i < nums.length;
		 i++) {
		
        if (nums[i] == 0)  {
			
            result[zeroesPos] = 0;
				
            zeroesPos += 1;
				
        
			}
    
		}
    int zeroCount = zeroesPos;
		 
    for (int i = 0;
		 i < nums.length;
		 i++) {
		
        if (nums[i] != 0) {
			
            result[zeroCount] = nums[i];
				
            zeroCount += 1;
				
        
			}
    
		}
    return result;
		

	}


}
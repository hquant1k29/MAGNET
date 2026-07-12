public class GPTCloneBench  {

 public int [] zeroFront(int [] nums)  {
	
    if (nums == null)  {
		
        return null;
			
    
		}
    int [] result = new int [nums.length];
		
    int newPos = 0;
		    for (int i = 0;
		 i < nums.length;
		 ++i)  {
		
        if (nums [i] == 0)  {
			
            result [newPos] = 0;
				
            newPos++;
				
        
			}
    
		}    for (int i = 0;
		 i < nums.length;
		 ++i)  {
		
        if (nums [i] != 0)  {
			
            result [newPos] = nums [i];
				
            newPos++;
				
        
			}
    
		}    return result;
		

	}


}
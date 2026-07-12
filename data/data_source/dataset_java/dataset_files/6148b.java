public class GPTCloneBench  {

public int [] zeroBack (int [] nums)  {
	
    if (nums == null)  {
		
        return null;
			
    
		}
    int nonzeroPos = nums.length - 1;
		
    for (int i = nums.length -1;
		 i >= 0;
		 -- i)  {
		
        if (nums [i] != 0)  {
			
            num [i] = num [nonzeroPos];
				
            num [nonzeroPos] = 0;
				
            -- nonzeroPos;
				
        
			}
    
		}
    return num;
		

	}


}
public class GPTCloneBench  {

public int [] zeroFront (int [] nums)  {
	
    if (nums == null)  {
		
        return null;
			
    
		}
    int currentIdx = 0;
		
    for (int i = 0;
		
    i < nums.length;
		 ++ i)  {
		
        if (nums [i] == 0)  {
			
            num [i] = num [currentIdx];
				
            num [currentIdx] = 0;
				
            ++ currentIdx;
				
        
			}
    
		}
    return num;
		

	}


}
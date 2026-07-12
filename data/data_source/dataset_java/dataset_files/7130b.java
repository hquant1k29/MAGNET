public class GPTCloneBench  {

public boolean haveThree(int[] nums)  {
	
    boolean flag = false;
		
    int count3 = 0;
		
    for (int i: nums)  {
		
        if (i == 3)  {
			
            if (flag)  {
				
                return false;
					
            
				}
            flag = true;
				
            count3++;
				
        
			} else  {
			
            flag = false;
				
        
			}
    
		}    return count3 == 3;
		

	}


}
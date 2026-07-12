public class GPTCloneBench  {

public boolean haveThree (int [] nums)  {
	
    int count = 0;
		
    boolean flag = false;
		
    for (Integer i : nums)  {
		
        if (i == 3)  {
			
            if (flag)  {
				
                return false;
					
            
				} else  {
				
                count ++;
					
                flag = true;
					
            
				}
        
			} else  {
			
            flag = false;
				
        
			}
    
		}
    return count == 3;
		

	}


}
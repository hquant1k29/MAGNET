public class GPTCloneBench  {

public boolean haveThree (int [] nums)  {
	
    int count = 0;
		
    boolean flag = false;
		
    int i = 0;
		
    while (i < nums.length)  {
		
        if (nums [i] == 3)  {
			
            if (flag)  {
				
                return false;
					
            
				} else  {
				
                count ++;
					
                flag = true;
					
            
				}
        
			} else  {
			
            flag = false;
				
        
			}
        i++;
			
    
		}
    return count == 3;
		

	}


}
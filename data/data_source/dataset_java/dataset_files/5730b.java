public class GPTCloneBench  {

public boolean haveThree (int [] nums)  {
	
    int count = 0;
		
    boolean flag = false;
		
    for (int i = 0;
		
    i < nums.length;
		 i ++)  {
		
        if (nums [i] == 3)  {
			
            count ++;
				
            flag = true;
				
        
			}
        if (flag == true && (nums[i] != 3))  {
			
            flag = false;
				
        
			}
        if (count > 2)  {
			
            return false;
				
        
			}
    
		}
    return count == 3;
		

	}


}
public class GPTCloneBench  {

public boolean haveThree(int[] nums)  {
	
    int count = 0;
		
    for (int num : nums)  {
		
        if (num == 3)  {
			
            count++;
				
            if (count > 3) return false;
				
        
			}
    
		}
    return count == 3;
		

	}


}
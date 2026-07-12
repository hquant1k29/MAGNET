public class GPTCloneBench  {

public int sum13 (int [] nums)  {
	
    int sum = 0;
		
    boolean skip = false;
		
    for (int num : nums)  {
		
        if (skip)  {
			
            skip = false;
				
            continue;
				
        
			}
        if (num == 13)  {
			
            skip = true;
				
            continue;
				
        
			}
        sum += num;
			
    
		}
    return sum;
		

	}


}
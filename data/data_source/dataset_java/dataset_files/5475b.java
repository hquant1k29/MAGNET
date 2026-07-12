public class GPTCloneBench  {

public int sum13 (int [] nums)  {
	
    int sum = 0;
		
    int i = 0;
		
    do  {
		
        if (nums [i] != 13)  {
			
            sum += nums [i];
				
        
			} else  {
			
            i ++;
				
        
			}
        i ++;
			
    
		} while (i < nums.length);
		
    return sum;
		

	}


}
public class GPTCloneBench  {

public int sum13( int[] nums ) {
	
    int i = 0, sum = 0;
		
    while( i < nums.length ) {
		
        if( nums[i] == 13 ) {
			
            i += 2;
				
        
			}else {
			
            sum += nums[i];
				
            i++;
				
        
			}
    
		}
    return sum;
		

	}


}
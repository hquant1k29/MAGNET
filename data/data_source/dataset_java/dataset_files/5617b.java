public class GPTCloneBench  {

public static int singleNumber (int [] nums)  {
	
    int answer = 0;
		
    for (int i = 0;
		
    i < nums.length;
		 i ++)  {
		
        int test = nums [i];
			
        int count = 0;
			
        for (int j = 0;
			 j < nums.length;
			 j++)  {
			
            if (test == nums[j])  {
				
                count++;
					
            
				}
        
			}
        if (count == 1)  {
			
            answer = nums [i];
				
        
			}
    
		}
    return answer;
		

	}


}
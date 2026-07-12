public class GPTCloneBench  {

 public static int singleNumber (int [] nums)  {
	
    int answer = 0;
		
    for (int i = 0;
		 i < nums.length;
		 i ++)  {
		
        boolean uniqueCounter = true;
			
        for (int j = 0;
			 j < nums.length;
			 j++)  {
			
            if (nums[i] == nums[j] && i != j)  {
				
               uniqueCounter = false;
					 
               break;
					
            
				}
        
			}
        if (uniqueCounter)  {
			
            answer = nums[i];
				
            break;
				
        
			}
    
		}
    return answer;
		

	}


}
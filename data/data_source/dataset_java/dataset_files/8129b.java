public class GPTCloneBench  {

 public static int singleNumber (int [] nums)  {
	
    int answer = 0;
		
    for (int i = 0;
		 i < nums.length;
		 i ++)  {
		
        for (int j = 0;
			 j < nums.length;
			 j++)  {
			
            if (nums[i] == nums[j] && i != j)  {
				
               break;
					 
            
				}
            if (j == nums.length-1)  {
				
               answer = nums[i];
					
            
				}
        
			}
    
		}
    return answer;
		

	}


}
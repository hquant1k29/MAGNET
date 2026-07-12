public class GPTCloneBench  {

 public static int singleNumber (int [] nums)  {
	
    int answer = 0;
		
    for (int i = 0;
		 i < nums.length;
		 i ++)  {
		
        int test = nums [i];
			
        boolean uniqueCounter = true;
			
        for (int j = 0;
			 j < nums.length;
			 j++)  {
			
            if (nums[j] == test && i != j)  {
				
               uniqueCounter = false;
					 
            
				}
        
			}
        if (uniqueCounter)  {
			
            answer = test;
				
        
			}
    
		}
    return answer;
		

	}


}
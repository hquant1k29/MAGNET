public class GPTCloneBench  {

 public boolean haveThree(int[] nums)  {
	
    int numberThreeCount = 0;
		
    boolean justHadThree = false;
		
    for (int i = 0;
		 i < nums.length;
		 i++)  {
		
        if (nums[i] == 3)  {
			
            if (justHadThree)  {
				
                return false;
					
            
				} else  {
				
                numberThreeCount++;
					
                justHadThree = true;
					
            
				}
        
			} else  {
			
            justHadThree = false;
				
        
			}
    
		}
    return numberThreeCount == 3;
		

	}


}
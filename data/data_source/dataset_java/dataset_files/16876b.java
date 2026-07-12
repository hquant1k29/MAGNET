public class GPTCloneBench  {

public int[] rotate(int[] nums, int k)  {
	
    for(int i = 0;
		 i < k;
		 i++) {
		
        int prev = nums[nums.length - 1];
			
        for(int j = 0;
			 j < nums.length;
			 j++) {
			
            int temp = nums[j];
				
            nums[j] = prev;
				
            prev = temp;
				
        
			}
    
		}
    return nums;
		

	}


}
public class GPTCloneBench  {

public int[] zeroFront(int[] nums)  {
	
    int j = nums.length - 1;
		
    for(int i = nums.length - 1;
		 i >= 0;
		 i--)  {
		
        if(nums[i] != 0)  {
			
            int temp = nums[i];
				
            nums[i] = nums[j];
				
            nums[j] = temp;
				
            j--;
				
        
			}
    
		}
    return nums;
		

	}


}
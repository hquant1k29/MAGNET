public class GPTCloneBench  {

public int[] zeroFront(int[] nums)  {
	
    int zero = 0, nonZero = nums.length-1;
		
    while(zero < nonZero)  {
		
        if(nums[zero] != 0)  {
			
            int temp = nums[zero];
				
            nums[zero] = nums[nonZero];
				
            nums[nonZero] = temp;
				
            nonZero--;
				
        
			} else  {
			
            zero++;
				
        
			}
    
		}
    return nums;
		

	}


}
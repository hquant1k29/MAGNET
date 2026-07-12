public class GPTCloneBench  {

public int[] zeroFront(int[] nums)  {
	
    int begin = 0;
		
    int end = nums.length - 1;
		
    while(begin <= end)  {
		
        if(nums[begin] == 0)  {
			
            begin++;
				
        
			} else  {
			
            int temp = nums[begin];
				
            nums[begin] = nums[end];
				
            nums[end] = temp;
				
            end--;
				
        
			}
    
		}
    return nums;
		

	}


}
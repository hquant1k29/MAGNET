public class GPTCloneBench  {

public int[] zeroFront(int[] nums)  {
	
    if (nums == null) return null;
		
    int writePos = 0;
		
    for (int readPos = 0;
		 readPos < nums.length;
		 readPos++)  {
		
        if (nums[readPos] == 0)  {
			
            int temp = nums[writePos];
				
            nums[writePos] = nums[readPos];
				
            nums[readPos] = temp;
				
            writePos++;
				
        
			}
    
		}
    return nums;
		

	}


}
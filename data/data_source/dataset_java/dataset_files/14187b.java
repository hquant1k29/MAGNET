public class GPTCloneBench  {

public int[] zeroFront(int[] nums)  {
	
    if (nums == null) return null;
		
    int nonZeros = nums.length - 1;
		
    for (int i = nums.length - 1;
		 i >= 0 ;
		 i--)  {
		
        if (nums[i] != 0)  {
			
            int t = nums[nonZeros];
				
            nums[nonZeros] = nums[i];
				
            nums[i] = t;
				
            nonZeros--;
				
        
			}
    
		}
    return nums;
		

	}


}
public class GPTCloneBench  {

 public int [] zeroFront (int [] nums)  {
	
    if (nums == null || nums.length == 0) return null;
		
    int[] result = new int[nums.length];
		
    int zeroPos = 0;
		
    int endPos = result.length - 1;
		
    int pos = 0;
		
    while (pos < nums.length)  {
		
        if (nums[pos] == 0)  {
			
            result[zeroPos++] = 0;
				
            pos++;
				 
        
			} else  {
			
            result[endPos--] = nums[pos++];
				
        
			}
    
		}
    return result;
		

	}


}
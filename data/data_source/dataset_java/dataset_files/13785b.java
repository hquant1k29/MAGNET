public class GPTCloneBench  {

public int[] zeroFront(int[] nums)  {
	
    int[] result = new int[nums.length];
		
    int index = 0;
		
    for(int num: nums)  {
		
        if(num==0)  {
			
            System.arraycopy(nums, index+1, nums, index, nums.length-index-1);
				
            index++;
				
        
			}
    
		}
    return result;
		

	}


}
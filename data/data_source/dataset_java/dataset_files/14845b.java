public class GPTCloneBench  {

public int [] rotate (int [] nums, int k)  {
	
    k %= nums.length;
		
    int[] result = new int[nums.length];
		
    for(int i=0;
		 i<k;
		 i++) {
		
        result[i] = nums[nums.length-k+i];
			
    
		}
    int j=0;
		
    for(int i=k;
		 i<nums.length;
		 i++) {
		
        result[i] = nums[j];
			
        j++;
			
    
		}
    return result;
		

	}


}
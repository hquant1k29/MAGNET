public class GPTCloneBench  {

public int singleNumber(int[] nums)  {
	
    int len = nums.length;
		
    Arrays.sort(nums);
		
    int single = 0;
		
    int cnt = 0;
		
    for(int i=0;
		i<len;
		i++) {
		
        single = single^nums[i];
			
        if(single==0) {
			
            cnt++;
				
        
			}
    
		}
    return nums[cnt];
		

	}


}
public class GPTCloneBench  {

public int sum13(int[] nums)  {
	
    int sum = 0;
		
    for(int i = 0;
		 i < nums.length;
		 i++ )
        sum = nums[i] != 13 ? sum + nums[i] : sum;
		
    return sum;
		

	}


}
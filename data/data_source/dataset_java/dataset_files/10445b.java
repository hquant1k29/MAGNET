public class GPTCloneBench  {

public int sum13(int[] nums)  {
	
    int sum = 0, i = 0;
		
    while (i < nums.length) sum += nums[i++] == 13? nums[i++]: nums[i];
		
    return sum;
		

	}


}
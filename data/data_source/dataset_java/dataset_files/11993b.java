public class GPTCloneBench  {

public int[] rotate(int[] nums, int k)  {
	
    if(nums.length == 1) return nums;
		
    int[] rotated = new int[nums.length];
		
    int len = nums.length;
		
    while(k > len) k -= len;
		
    for(int i = 0;
		 i < len;
		 i++) rotated[(i+k)%len] = nums[i];
		
    return rotated;
		

	}


}
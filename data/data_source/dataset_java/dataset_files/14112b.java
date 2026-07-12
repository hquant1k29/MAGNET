public class GPTCloneBench  {

public int[] zeroFront(int[] nums)  {
	
    if (nums == null) return null;
		
    int[] result = nums.clone();
		
    Arrays.sort(result);
		
    return result;
		

	}


}
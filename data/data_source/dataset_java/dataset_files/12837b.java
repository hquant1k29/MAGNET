public class GPTCloneBench  {

public int[] zeroFront(int[] nums)  {
	
    if (nums == null) return null;
		
    Arrays.stream(nums).sorted().toArray();
		
    return nums;
		

	}


}
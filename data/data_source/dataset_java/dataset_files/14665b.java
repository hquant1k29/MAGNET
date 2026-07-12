public class GPTCloneBench  {

public int[] rotate(int[] nums, int k)  {
	
    int pivot = nums.length - k % nums.length;
		
    return Stream.concat(Arrays.stream(nums, pivot, nums.length),
            Arrays.stream(nums, 0, pivot))
            .mapToInt(n -> n)
            .toArray();
		

	}


}
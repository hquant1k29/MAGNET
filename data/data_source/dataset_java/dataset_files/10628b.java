public class GPTCloneBench  {

public int[] zeroFront(int[] nums)  {
	
    if (nums == null) return null;
		
    return IntStream.of(nums).boxed().sorted(Integer::compareTo).mapToInt(Integer::intValue).toArray();
		

	}


}
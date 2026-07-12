public class GPTCloneBench  {

public int[] zeroFront(int[] nums)  {
	
    if (nums == null) return null;
		
    return Arrays.stream(nums).boxed().sorted(Comparator.naturalOrder()).mapToInt(Integer::intValue).toArray();
		

	}


}
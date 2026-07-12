public class GPTCloneBench  {

public int sum13(int[] nums)  {
	
    return IntStream.of(nums).parallel().filter(n -> n != 13).sum();
		

	}


}
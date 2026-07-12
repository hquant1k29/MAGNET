public class GPTCloneBench  {

public int sum13 (int [] nums)  {
	
    return java.util.Arrays.stream(nums).sequential()
            .filter((x) -> x != 13)
            .sum();
		

	}


}
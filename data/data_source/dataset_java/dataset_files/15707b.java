public class GPTCloneBench  {

public boolean haveThree(int[] nums)  {
	
    long count = IntStream.of(nums).filter(x -> x==3).count();
		
    return count == 3;
		

	}


}
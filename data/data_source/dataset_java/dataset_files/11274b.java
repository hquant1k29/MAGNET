public class GPTCloneBench  {

public boolean haveThree(int[] nums)  {
	
    return Arrays.stream(nums).filter(num -> num == 3).count() == 3;
		

	}


}
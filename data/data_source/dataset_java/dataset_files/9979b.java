public class GPTCloneBench  {

public boolean haveThree(int[] nums)  {
	
    int count = (int) Arrays.stream(nums).filter(i -> i == 3).count();
		
    return count == 3;
		

	}


}
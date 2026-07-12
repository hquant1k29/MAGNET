public class GPTCloneBench  {

public boolean haveThree(int[] nums)  {
	
    List<Integer> listNums = Arrays.stream(nums).boxed().collect(Collectors.toList());
		
    return Collections.frequency(listNums, 3) == 3;
		

	}


}
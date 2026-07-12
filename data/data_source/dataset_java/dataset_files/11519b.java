public class GPTCloneBench  {

public static String sequenceNums (int [] nums)  {
	
    String str = Arrays.stream(nums)
                    .mapToObj(String::valueOf)
                    .collect(Collectors.joining("-"));
		
    return str;
		

	}


}
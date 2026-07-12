public class GPTCloneBench  {

 public static String sequenceNums (int [] nums)  {
	
    String str = IntStream.of(nums)
                    .mapToObj(Integer::toString)
                    .collect(Collectors.joining("-"));
		
    return str;
		

	}


}
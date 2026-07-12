public class GPTCloneBench  {

 public static String sequenceNums (int [] nums)  {
	
    StringBuilder sb = new StringBuilder();
		
    Arrays.stream(nums).forEach(num -> sb.append(num).append("-"));
		
    return sb.toString().substring(0, sb.length()-1);
		

	}


}
public class GPTCloneBench  {

 public static String sequenceNums (int [] nums)  {
	
    StringBuilder sb = new StringBuilder(Arrays.toString(nums));
		
    return sb.deleteCharAt(0).deleteCharAt(sb.length()-1).toString().replace(", ", "-");
		

	}


}
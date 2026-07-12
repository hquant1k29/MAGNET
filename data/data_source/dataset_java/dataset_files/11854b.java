public class GPTCloneBench  {

 public static String sequenceNums (int [] nums)  {
	
    String str = Arrays.toString(nums);
		
    return str.substring(1, str.length()-1).replace(", ", "-");
		

	}


}
public class GPTCloneBench  {

public static String sequenceNums (int [] nums)  {
	
    StringJoiner sj = new StringJoiner("-");
		
    for(int num : nums) {
		
        sj.add(String.valueOf(num));
			
    
		}
    return sj.toString();
		

	}


}
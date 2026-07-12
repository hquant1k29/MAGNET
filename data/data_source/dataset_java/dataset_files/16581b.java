public class GPTCloneBench  {

 public static String sequenceNums (int [] nums)  {
	
    String str = "";
		
    for(int num : nums)  {
		
        str += num + "-";
			
    
		}
    return str.substring(0, str.length()-1);
		

	}


}
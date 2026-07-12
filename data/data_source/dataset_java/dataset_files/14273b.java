public class GPTCloneBench  {

 public static String sequenceNums (int [] nums)  {
	
    StringBuffer sb = new StringBuffer();
		
    for(int num : nums)  {
		
        sb.append(num).append("-");
			
    
		}
    return sb.toString().substring(0, sb.length()-1);
		

	}


}
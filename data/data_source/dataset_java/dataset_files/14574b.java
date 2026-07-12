public class GPTCloneBench  {

 public static String sequenceNums (int [] nums)  {
	
    String str = "";
		
    for(int i = 0;
		 i < nums.length;
		 i++)  {
		
        str += nums[i] + ( i < nums.length-1 ? "-" : "");
			
    
		}
    return str;
		

	}


}
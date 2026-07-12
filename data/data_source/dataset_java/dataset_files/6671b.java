public class GPTCloneBench  {

 public static String sequenceNums (int [] nums)  {
	
    StringBuilder sb = new StringBuilder ();
		
    if (nums == null || nums.length == 0) return sb.toString ();
		
    int begin = nums [0], end = nums [0];
		
    for (int cur : nums)  {
		
        if (cur - end <= 1)  {
			
            end = cur;
				
        
			} else  {
			
            appendRangeUsingSwitch(sb, begin, end);
				
            begin = end = cur;
				
        
			}
    
		}
    appendRangeUsingSwitch (sb, begin, end);
		
    return sb.substring (1);
		

	}


}
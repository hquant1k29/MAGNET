public class GPTCloneBench  {

public static String sequenceNums (int [] nums)  {
	
    StringBuilder sb = new StringBuilder ();
		
    if (nums.length == 0) return sb.toString ();
		
    int begin = nums [0], end = nums [0];
		
    int i = 0;
		
    while (i < nums.length)  {
		
      int cur = nums[i];
			 
      if (cur - end <= 1)  {
			
        end = cur;
				
        i++;
				
      
			}
      else  {
			
        appendRange (sb, begin, end);
				
        begin = end = cur;
				
      
			}
    
		}
    appendRange (sb, begin, end);
		
    return sb.substring (1);
		

	}


}
public class GPTCloneBench  {

public static String sequenceNums (int [] nums)  {
	
    if (nums.length == 0) return "";
		
    StringBuilder sb = new StringBuilder();
		
    int start = nums[0], stop = nums[0];
		
    for (int i = 1;
		 i < nums.length;
		 i++)  {
		
        if (nums[i] - stop <= 1) stop = nums[i];
			
        else  {
			
            sb.append(buildRange(start, stop));
				
            start = stop = nums[i];
				
        
			}
    
		}
    sb.append(buildRange(start, stop));
		
    return sb.toString();
		

	}


}
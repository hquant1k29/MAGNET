public class GPTCloneBench  {

public static String sequenceNums(int[] nums)  {
	
    String result = "";
		
    if (nums.length != 0)  {
		
        int start = nums[0];
			
        int end = nums[0];
			
        for (int num : nums)  {
			
            if (num - end <= 1) end = num;
				
            else  {
				
                result += formatRange(start, end) + ",";
					
                start = end = num;
					
            
				}
        
			}
        result += formatRange(start, end);
			
    
		}
    return result;
		

	}


}
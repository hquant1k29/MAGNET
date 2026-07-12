public class GPTCloneBench  {

public static String sequenceNums (int [] nums)  {
	
    StringBuffer sb = new StringBuffer ();
		
    int start = nums [0], finish = nums [0];
		
    for (int next : nums)  {
		
        if (next - finish <= 1) finish = next;
			
        else  {
			
            sb.append(stringifyRange(start, finish)).append(",");
				
            start = finish = next;
				
        
			}
    
		}
    sb.append(stringifyRange(start, finish));
		
    return sb.substring (0, sb.length()-1);
		

	}


}
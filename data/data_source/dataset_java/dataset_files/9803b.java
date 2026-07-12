public class GPTCloneBench  {

public static int solution (Integer number)  {
	
    String binary = Integer.toOctalString(number);
		
    String [] gaps = binary.split ("1");
		
    int maxGap = 0;
		
    for (int i = 0;
		 i < gaps.length;
		 i++)  {
		
        int gapSize = gaps[i].length();
			
        if (gaps[i].contains("0") && gapSize > maxGap)  {
			
            maxGap = gapSize;
				
        
			}
    
		}
    return maxGap;
		

	}


}
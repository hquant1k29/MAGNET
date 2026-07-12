public class GPTCloneBench  {

 public static int solution (Integer number)  {
	
    String binary = Integer.toBinaryString (number);
		
    String [] gaps = binary.split ("1");
		
    int maxGap = 0;
		
    int gapLength;
		
    for (String gap : gaps)  {
		
        gapLength = gap.length();
			
        if (gapLength > maxGap)  {
			
            maxGap = gapLength;
				
        
			}
    
		}
    return maxGap;
		

	}


}
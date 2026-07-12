public class GPTCloneBench  {

 public static int solution (Integer number)  {
	
    String binary = Integer.toBinaryString (number);
		
    String[] gaps = binary.split("1");
		
    int longestGap = 0;
		
    for (int i = 0;
		 i < gaps.length - 1;
		 i++)  {
		
        if (gaps[i].contains("0"))  {
			
            int gapLength = gaps[i].length();
				
            longestGap = Math.max(longestGap, gapLength);
				
        
			}
    
		}
    return longestGap;
		

	}


}
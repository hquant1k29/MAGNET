public class GPTCloneBench  {

 private static int solution (int N)  {
	
    int maxGap = 0;
		
    String binaryStr = Integer.toBinaryString (N);
		 
    int lenOfStr = binaryStr.length ();
		
    int currGap = 0;
		
    for (int i = 0;
		 i < lenOfStr;
		 i++)  {
		
        char currChar = binaryStr.charAt (i);
			
        if (currChar == '0')  {
			
            currGap++;
				
        
			}
        else  {
			
            maxGap = Math.max (currGap, maxGap);
				
            currGap = 0;
				 
        
			}
    
		}
    return maxGap;
		

	}


}
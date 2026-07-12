public class GPTCloneBench  {

 private static int solution (int N)  {
	
    int maxGap = 0;
		
    char [] binaryChars = Integer.toBinaryString (N).toCharArray();
		 
    int lenOfStr = binaryChars.length;
		
    int currGap = 0;
		
    for (int i = 0;
		 i < lenOfStr;
		 i++)  {
		
        char currChar = binaryChars[i];
			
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
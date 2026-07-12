public class GPTCloneBench  {

 private static int solution (int N)  {
	
    int maxGap = 0;
		
    String binaryStr = Integer.toBinaryString (N);
		
    int lenOfStr = binaryStr.length ();
		
    for (int i = 0;
		 i < lenOfStr;
		 i++)  {
		
        char currChar = binaryStr.charAt (i);
			
        if (currChar == '0')  {
			
            int zerosLen = binaryStr.indexOf ('1', i) - i;
				
            if (zerosLen > 0)  {
				
                maxGap = Math.max (zerosLen, maxGap);
					
            
				}
        
			}
    
		}
    return maxGap;
		

	}


}
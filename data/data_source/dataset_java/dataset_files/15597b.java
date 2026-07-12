public class GPTCloneBench  {

 private static int solution (int N)  {
	
    int maxGap = 0;
		
    String binaryStr = Integer.toBinaryString (N);
		
    int prevIndex = -1;
		
    int nextIndex = binaryStr.indexOf ('1');
		 
    while (nextIndex != -1)  {
		
        int zerosLen = nextIndex - prevIndex - 1;
			
        if (zerosLen > 0)  {
			
            maxGap = Math.max (zerosLen, maxGap);
				
        
			}
        prevIndex = nextIndex;
			
        nextIndex = binaryStr.indexOf ('1', nextIndex + 1);
			
    
		}
    return maxGap;
		

	}


}
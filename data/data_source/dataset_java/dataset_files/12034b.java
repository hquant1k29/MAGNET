public class GPTCloneBench  {

 private static int solution (int N)  {
	
    int maxGap = 0;
		
    String binaryStr = Integer.toBinaryString (N);
		
    int oneIndex = binaryStr.indexOf ('1');
		
    while (oneIndex != -1)  {
		
        int zerosLen = oneIndex - 1;
			
        if (zerosLen > 0)  {
			
            maxGap = Math.max (zerosLen, maxGap);
				
        
			}
        oneIndex = binaryStr.indexOf ('1', oneIndex + 1);
			
    
		}
    return maxGap;
		

	}


}
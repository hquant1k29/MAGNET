public class GPTCloneBench  {

 private static int solution (int N)  {
	
    int maxGap = 0;
		
    int currGap = 0;
		
    while (N > 0)  {
		 
        int remainder = N % 2;
			
        if (remainder == 0)  {
			
            currGap++;
				 
        
			}
        else  {
			
            maxGap = Math.max (currGap, maxGap);
				
            currGap = 0;
				 
        
			}
        N = N / 2;
			
    
		}
    return maxGap;
		

	}


}
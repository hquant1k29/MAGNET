public class GPTCloneBench  {

private static int solution(int N)  {
	
    int gap = 0, gapCounter = 0;
		
    boolean counting = false;
		
    while (N > 0) {
		
        if ((N & 1) == 1) {
			
            gap = Math.max(gap, gapCounter);
				
            gapCounter = 0;
				
            counting = true;
				
        
			} else if (counting)  {
			
            gapCounter++;
				
        
			}
        N >>= 1;
			
    
		}
    return gap;
		

	}


}
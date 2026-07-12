public class GPTCloneBench  {

private static int solution(int N)  {
	
    int maxGap = 0;
		
    int currentGap = 0;
		
    while (N != 0 && N % 2 == 0)  {
		
        N /= 2;
			
    
		}
    while (N != 0)  {
		
        if (N % 2 == 0)  {
			
            currentGap++;
				
        
			} else  {
			
            maxGap = Math.max(currentGap, maxGap);
				
            currentGap = 0;
				
        
			}
        N /= 2;
			
    
		}
    return maxGap;
		

	}


}
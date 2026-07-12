public class GPTCloneBench  {

 public static int solution (int X, int [] A)  {
	
    int answer = -1;
		
    int[] solutionMonitor = new int[X];
		
    int filledSpots = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if(solutionMonitor[A[i]-1] == 0) {
			
            solutionMonitor[A[i]-1] = A[i];
				
            filledSpots++;
				
            if (filledSpots == X) {
				
                answer = i;
					
                break;
					
            
				}
        
			}
    
		}
    return answer;
		

	}


}
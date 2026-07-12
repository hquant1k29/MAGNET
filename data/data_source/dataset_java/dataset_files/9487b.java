public class GPTCloneBench  {

 public static int solution (int X, int [] A)  {
	
    int [] positions = new int [X + 1];
		
    int numXs = 0;
		
    int answer = -1;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (positions[A[i]] == 0)  {
			
            numXs++;
				
            positions[A[i]] = i;
				
            if (numXs == X)  {
				
                answer = i;
					
                break;
					
            
				}
        
			}
    
		}
    return answer;
		

	}


}
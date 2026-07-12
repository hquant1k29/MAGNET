public class GPTCloneBench  {

public static int solution (int X, int [] A)  {
	
    int [] counter = new int [X + 1];
		
    int answer = -1;
		
    int count = 0;
		
    for (int i = 0;
		
    i < A.length;
		  i++)  {
		
        if (counter[A[i]] == 0)  {
			
            counter[A[i]] = A[i];
				
            count += 1;
				
            if (count == X)  {
				
                answer = i;
					
            
				}
        
			}
    
		}
    return answer;
		

	}


}
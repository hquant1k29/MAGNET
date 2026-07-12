public class GPTCloneBench  {

 public static int solution (int X, int [] A)  {
	
    int answer = -1;
		
    int [] locations = new int [X+1];
		
    int totalXs = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (locations[A[i]-1] == 0)  {
			
            locations[A[i]-1] += i;
				
            totalXs++;
				
            if (totalXs == X)  {
				
                return i;
					
            
				}        
			}
    
		}
    return answer;
		

	}


}
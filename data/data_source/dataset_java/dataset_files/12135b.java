public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    boolean[] seen = new boolean[X + 1];
		
    int unseen = X;
		
    int totalSum = (X * (X + 1)) / 2;
		    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X && !seen[A[i]])  {
			
            seen[A[i]] = true;
				
            totalSum -= A[i];
				
            if (totalSum == 0)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}
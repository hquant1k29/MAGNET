public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int [] seen = new int[X+1];
		
    int leftToSee = X;
		
    for (int i=0;
		 i<A.length;
		 i++)  {
		
        if (seen[A[i]] == 0)  {
			
            seen[A[i]] = 1;
				
            leftToSee -= 1;
				
        
			}
        if (leftToSee == 0) return i;
			
    
		}
    return -1;
		   

	}


}
public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int jumps = X;
		
    int mo = new int[X+1];
		
    for(int i=0;
		i<X;
		i++)  {
		
        if(mo[A[i]] == 0)  {
			
            mo[A[i]] = 1;
				
            jumps--;
				
        
			}
        if(jumps == 0) return i;
			
    
		}
    return -1;
		

	}


}
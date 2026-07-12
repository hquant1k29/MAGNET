public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    boolean[] sequence = new boolean[X+1];
		
    int counter = X;
		
    for(int i=0;
		i<A.length;
		i++) {
		
        if (!sequence[A[i]])  {
			
            sequence[A[i]] = true;
				
            counter--;
				
        
			}
        if (counter == 0) return i;
			
    
		}
    return -1;
		

	}


}
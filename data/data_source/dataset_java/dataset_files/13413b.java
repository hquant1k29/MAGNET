public class GPTCloneBench  {

public int solution(int X, int [] A)  {
	
    boolean[] leafPositions = new boolean[X+1];
		
    int covered = X;
		
    for (int time=0;
		 time<A.length;
		 time++)  {
		
        if (!leafPositions[A[time]])  {
			
            leafPositions[A[time]] = true;
				
            covered--;
				
            if (covered == 0) return time;
				
        
			}
    
		}
    return -1;
		

	}


}
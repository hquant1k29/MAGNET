public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    boolean[] indicator = new boolean[X+1];
		
    int count = 0;
		    for (int idx = 0;
		 idx < A.length;
		 idx++)  {
		
        if (A[idx] <= X && !indicator[A[idx]])  {
			 
            count++;
				 
            indicator[A[idx]] = true;
				 
        
			}
        if (count == X)  {
			 return idx;
				 
			}
    
		}    return -1;
		

	}


}
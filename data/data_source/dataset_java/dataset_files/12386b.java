public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int count = 0;
		
    boolean[] exists = new boolean[X+1];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if(!exists[A[i]])  {
			
            exists[A[i]] = true;
				
            count++;
				
        
			}
        if(count==X) return i;
			
    
		}
    return -1;
		

	}


}
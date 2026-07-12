public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int time = -1;
		
    int unique = 0;
		
    int[] set = new int[X + 1];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (set[A[i]] == 0 && A[i] <= X)  {
			
            unique++;
				
            set[A[i]]++;
				
        
			}
        if (unique == X)  {
			
            return i;
				
        
			}
    
		}
    return time;
		

	}


}
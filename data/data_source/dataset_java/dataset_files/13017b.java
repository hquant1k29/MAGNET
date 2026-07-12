public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] leaves = new int[X+1];
		
    int total = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X && leaves[A[i]] == 0)  {
			
            total ++;
				
            leaves [A[i]] = 1;
				
        
			}
        if (total == X) return i;
			
    
		}
    return -1;
		

	}


}
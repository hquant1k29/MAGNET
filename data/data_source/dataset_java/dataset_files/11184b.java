public class GPTCloneBench  {

public int solution(int X, int [] A)  {
	
    int sum = 0;
		
    int[] leafFallenAt = new int[X + 1];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (leafFallenAt[A[i]] == 0)  {
			
            leafFallenAt[A[i]] = 1;
				
            sum += 1;
				
            if (sum == X) return i;
				
        
			}
    
		}
    return -1;
		

	}


}
public class GPTCloneBench  {

public static int solution(int X, int []A)  {
	
    int step = -1;
		
    int[] counter = new int[X + 1];
		
    for(int i = 0;
		 i < A.length;
		 i++)  {
		
        if(counter[A[i]] == 0)  {
			
            counter[A[i]] = A[i];
				
            step++;
				
            if(step == X) return i;
				
        
			}
    
		}
    return -1;
		

	}


}
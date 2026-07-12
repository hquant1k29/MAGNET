public class GPTCloneBench  {

public static int solution(int X, int []A)  {
	
    int stepsLeft = X;
		
    int[] counter = new int[X+1];
		
    for(int i = 0;
		 i < A.length;
		 i++)  {
		
        if(counter[A[i]]++ == 0)  {
			
            stepsLeft--;
				
            if(stepsLeft == 0) return i;
				
        
			}
    
		}
    return -1;
		

	}


}
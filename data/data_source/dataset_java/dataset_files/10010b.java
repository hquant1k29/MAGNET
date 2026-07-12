public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] marks = new int[X + 1];
		
    int steps = X;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if(marks[A[i]] == 0)  {
			
            marks[A[i]] = 1;
				
            steps--;
				
            if (steps == 0)
                return i;
				
        
			}
    
		}
    return -1;
		

	}


}
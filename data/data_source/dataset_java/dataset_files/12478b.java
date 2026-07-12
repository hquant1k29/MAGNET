public class GPTCloneBench  {

public int solution(int X, int [] A)  {
	
    int time = -1;
		
    int completed = 0;
		
    boolean[] checked = new boolean[X+1];
		
    for(int i = 0;
		 i < A.length;
		 i++)  {
		
        if(A[i] <= X && !checked[A[i]])  {
			
            checked[A[i]] = true;
				
            completed++;
				
        
			}
        if(completed == X)  {
			
            time = i;
				
            break;
				
        
			}
    
		}
    return time;
		

	}


}
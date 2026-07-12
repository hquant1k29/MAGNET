public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] pos = new int[X+1];
		
    int time = -1;
		
    for(int i=0;
		 i<A.length;
		 i++) {
		
        if(A[i] <= X && pos[A[i]] == 0)  {
			
            pos[A[i]]++;
				
        
			}
        if(Arrays.stream(pos).min().getAsInt() > 0 && time == -1)  {
			
            time = i;
				
        
			}
    
		}
    return time;
		

	}


}
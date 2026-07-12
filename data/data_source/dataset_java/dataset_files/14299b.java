public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    HashSet<Integer> s = new HashSet<Integer>();
		
    int time = -1;
		
    for(int i=0;
		 i<A.length;
		 i++)  {
		
        if(A[i] <= X)  {
			
            s.add(A[i]);
				
            time = i;
				
        
			}
        if(s.size() == X) break;
			
    
		}
    return time;
		

	}


}
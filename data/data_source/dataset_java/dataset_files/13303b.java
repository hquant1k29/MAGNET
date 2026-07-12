public class GPTCloneBench  {

 public int solution(int X, int [] A)  {
	
    Boolean [] set = new Boolean[X+1];
		
    for(int i = 0;
		 i < set.length;
		 i++)
        set[i] = false;
		
    int sum = 0;
		
    for(int i = 0;
		 i < A.length;
		 i++) {
		
        if (set[A[i]] == false) {
			
            set[A[i]] = true;
				
            sum ++;
				
        
			}
        if (sum == X)
            return i;
			
    
		}
    return -1;
		

	}


}
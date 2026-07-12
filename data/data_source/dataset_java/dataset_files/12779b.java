public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int time = -1, cmp = 0;
		
    Boolean check[] = new Boolean[X+1];
		
    Arrays.fill(check, Boolean.FALSE);
		
    for(int x=0;
		 x<A.length;
		 x++) {
		
        if(A[x]<=X && !check[A[x]]) {
			
            check[A[x]]=true;
				
            cmp++;
				
        
			}
        if(cmp==X) {
			
            time=x;
				
        
			}
    
		}
    return time;
		

	}


}
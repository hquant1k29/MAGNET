public class GPTCloneBench  {

  public static int solution (int X, int [] A)  {
	
    HashSet<Integer> values = new HashSet < Integer > ();
		
    int i = 0;
		
    while(i<A.length)  {
		
        if(values.add(A[i])) {
			
            X--;
				
        
			}
        if(X == 0) return i;
			
        i++;
			
    
		}
    return -1;
		

	}


}
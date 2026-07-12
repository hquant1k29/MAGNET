public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    List < Integer > list = new LinkedList < Integer > ();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X)  {
			
            list.add(A[i]);
				
            if (list.size() == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}
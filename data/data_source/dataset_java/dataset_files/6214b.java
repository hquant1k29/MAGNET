public class GPTCloneBench  {

 public int solution (final int X, final int [] A)  {
	
    LinkedList<Integer> track = new LinkedList<>();
		
    for (int i = 1;
		 i <= X;
		 i++)  {
		
        track.add(i);
			
    
		}
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        track.remove(new Integer(A[i]));
			
        if (track.isEmpty())  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}
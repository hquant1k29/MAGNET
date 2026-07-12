public class GPTCloneBench  {

 public int solution (final int X, final int [] A)  {
	
    ArrayList<Integer> track = new ArrayList<>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!track.contains(A[i]) && A[i] <= X)  {
			
            track.add(A[i]);
				
            if (track.size() == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}
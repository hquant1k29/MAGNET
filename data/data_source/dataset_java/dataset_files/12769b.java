public class GPTCloneBench  {

 public int solution (final int X, int[] A)  {
	
     List<Integer> l=new ArrayList<>();
		
    for(int i=0;
		i<A.length;
		i++) {
		
        if(!l.contains(A[i])&&A[i]<=X) {
			
            l.add(A[i]);
				
            if(l.size()==X)return i;
				
        
			}
    
		}
    return -1;
		

	}


}
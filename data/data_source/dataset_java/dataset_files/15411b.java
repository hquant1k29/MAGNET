public class GPTCloneBench  {

public static int solution (int X, int [] A)  {
	
    List<Integer> list = new ArrayList<>();
		
    for(int i=0;
		 i<A.length;
		 i++)  {
		
        if(!list.contains(A[i]))  {
			
            list.add(A[i]);
				
            if(list.size()==X) 
                return i;
				
        
			}
    
		}
    return -1;
		

	}


}
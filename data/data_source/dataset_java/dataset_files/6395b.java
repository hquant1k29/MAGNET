public class GPTCloneBench  {

    
public int solution (int X, int [] A)  {
	
    LinkedList<Integer> list = new LinkedList<>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!list.contains(A[i]) && A[i] <= X)  {
			
            list.add(A[i]);
				
            if (list.size() == X) return i;
				
        
			}
    
		}
    return -1;
		

	}


}
public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    ArrayList<Integer> list = new ArrayList<>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X && !list.contains(A[i]))  {
			
            list.add(A[i]);
				
            if (list.size() == X) return i;
				
        
			}
    
		}
    return -1;
		

	}


}
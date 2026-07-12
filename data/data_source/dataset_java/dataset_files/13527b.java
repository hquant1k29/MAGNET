public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    BinaryHeap<Integer> heap = new BinaryHeap<Integer>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X)  {
			
            heap.add(A[i]);
				
            if (heap.size() == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	} 


}
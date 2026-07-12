public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    AVLTree<Integer> tree = new AVLTree<Integer>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X)  {
			
            tree.insert(A[i]);
				
            if (tree.size() == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}
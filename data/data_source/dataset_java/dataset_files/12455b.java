public class GPTCloneBench  {

 public IntList get (int i)  {
	
    if (i < 0) 
        throw new IndexOutOfBoundsException ("Index is negative!");
		
    
    IntList current = this;
		
    for (int j = 0;
		 j < i;
		 j++)  {
		
        if (current.next == null)
            throw new IndexOutOfBoundsException("Index exceeds bounds");
			 
        current = current.next;
			
    
		}    return current;
		

	}


}
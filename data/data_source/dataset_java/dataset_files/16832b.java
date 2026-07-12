public class GPTCloneBench  {

 public IntList get(int i)  {
	
	if (i < 0)
	 throw new IndexOutOfBoundsException("Index can't be negative!");
		
	 
	IntList index = this;
		
	while(i > 0)  {
		
	 if (index.next == null)
	  throw new IndexOutOfBoundsException("Index exceeds bounds!");
			
	 index = index.next;
			
	 i--;
			
	 
		}
	 return index;
		

	}


}
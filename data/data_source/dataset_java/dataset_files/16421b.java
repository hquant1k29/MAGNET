public class GPTCloneBench  {

public IntList get(int i)  {
	
    IntList p = this;
		
    for (int j = 0;
		 j < i;
		 j++)  {
		
        if(p.next == null) throw new IndexOutOfBoundsException("Index exceeds bounds");
			
        p = p.next;
			
    
		}
    return p;
		

	}


}
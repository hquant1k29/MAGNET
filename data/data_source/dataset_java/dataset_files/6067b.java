public class GPTCloneBench  {

public IntList get (int i)  {
	
    if (i < 0)  {
		
        throw new IndexOutOfBoundsException ("Index is negative!");
			
    
		}
    while (i > 0)  {
		
        if (next != null)  {
			
            return next.get (i - 1);
				
        
			}
        throw new IndexOutOfBoundsException ("Index exceeds bounds");
			
    
		}
    return this;
		

	} 


}
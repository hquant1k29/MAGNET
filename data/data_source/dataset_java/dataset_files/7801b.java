public class GPTCloneBench  {

public IntList get(int i)  {
	
    if (i < 0)  {
		
        throw new IndexOutOfBoundsException();
			
    
		} 
    if (i == 0)  {
		
        return this;
			
    
		} else  {
		
        if (next == null)  {
			
            throw new IndexOutOfBoundsException();
				
        
			}
        return next.get(i - 1);
			
    
		}

	}


}
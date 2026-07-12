public class GPTCloneBench  {

public IntList get(int i)  {
	
    if (i < 0)  {
		
        throw new IndexOutOfBoundsException();
			
    
		} 
    if (i != 0 && next != null)  {
		
        return next.get(i - 1);
			
    
		}
    if (i == 0)  {
		
        return this;
			
    
		}
    return null;
		

	}


}
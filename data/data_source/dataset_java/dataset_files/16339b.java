public class GPTCloneBench  {

public IntList get(int i)  {
	
    if (i < 0 || i >= this.size())  {
		
        throw new IndexOutOfBoundsException();
			
    
		}
    if (i == 0)
        return this;
		
    return next.get(i - 1);
		

	}


}
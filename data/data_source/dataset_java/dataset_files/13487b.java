public class GPTCloneBench  {

public IntList get(int i)  {
	
    if (i == 0)
        return this;
		
    else if (next != null)
        return next.get(--i);
		
    else
        throw new NoSuchElementException("Index is out of bounds");
		

	}


}
public class GPTCloneBench  {

public int calculateHashCode ()  {
	
    int hashCode = 1;
		
    Iterator i = getIterator ();
		
    while (i.hasNext ())  {
		
        Object obj = i.next ();
			
        hashCode = 31 * hashCode + (obj == null ? 0 : obj.hashCode ());
			
    
		}
    return hashCode;
		

	}


}
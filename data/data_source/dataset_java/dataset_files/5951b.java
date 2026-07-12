public class GPTCloneBench  {

public int hashCode ()  {
	
    int hashCode = 1;
		
    for (Iterator i = iterator ();
		 i.hasNext ();
		)  {
		
        Object obj = i.next ();
			
        hashCode = 31 * hashCode + (obj == null ? 0 : obj.hashCode ());
			
    
		}
    return hashCode;
		

	}


}
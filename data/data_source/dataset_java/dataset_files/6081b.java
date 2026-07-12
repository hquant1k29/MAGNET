public class GPTCloneBench  {

public int hashCode ()  {
	
    int hashCode = 1;
		
    while (iterator ().hasNext ())  {
		
        Object obj = iterator ().next ();
			
        hashCode = 31 * hashCode + (obj == null ? 0 : obj.hashCode ());
			
    
		}
    return hashCode;
		

	}


}
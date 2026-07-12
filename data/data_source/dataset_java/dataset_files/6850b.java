public class GPTCloneBench  {

 public int hashCode ()  {
	 int hashCode = 0;
		
    Iterator i = iterator ();
		
    while (i.hasNext ())  {
		
        Object obj = i.next ();
			
        int m = (obj == null ? 0 : obj.hashCode ()) ^ hashCode;
			
        hashCode = (hashCode * 31) ^ m;
			
    
		}
    return hashCode;
		

	}


}
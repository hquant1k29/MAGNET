public class GPTCloneBench  {

 public int hashCode()  {
	
    int hashCode = 1;
		 
    for(Object o: list.toArray()) {
		
        hashCode = 31 * hashCode + (o == null ? 0 : o.hashCode());
			
    
		}
    return hashCode;
		

	}


}
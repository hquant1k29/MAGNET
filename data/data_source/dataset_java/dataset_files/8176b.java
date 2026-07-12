public class GPTCloneBench  {

 public int hashCode()  {
	
    int hashCode = 1;
		
    int end = end();
		
    for (int i = 0;
		 i < end;
		 i++)  {
		
      Object obj = get(i);
			
      hashCode = 31 * hashCode + (obj == null ? 0 : obj.hashCode());
			
    
		}
    return hashCode;
		

	}


}
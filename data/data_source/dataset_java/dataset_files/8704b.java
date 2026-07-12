public class GPTCloneBench  {

 public int hashCode()  {
	
    int hashCode = 1;
		
    for (int i = 0;
		 i < array.length;
		 ++i)  {
		
        Object obj = array[i];
			
        hashCode = 31 * hashCode + (obj == null ? 0 : obj.hashCode());
			
    
		}
    return hashCode;
		

	}


}
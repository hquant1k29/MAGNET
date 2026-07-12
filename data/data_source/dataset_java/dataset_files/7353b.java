public class GPTCloneBench  {

 public int hashCode()  {
	
    int hashCode = 1;
		
    for (Object obj : this.array)  {
		
        hashCode = 31 * hashCode + (obj == null ? 0 : obj.hashCode());
			
    
		}
    return hashCode;
		

	}


}
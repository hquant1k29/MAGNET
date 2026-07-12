public class GPTCloneBench  {

public boolean equals(Object object)  {
	
    if (object == this) return true;
		
    if (object instanceof CircularList)  {
		
        CircularList<?> otherList = (CircularList<?>) object;
			
        return Objects.equals(this.first, otherList.first);
			
    
		} else  {
		
      return false;
			
    
		}

	}


}
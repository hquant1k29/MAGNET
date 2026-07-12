public class GPTCloneBench  {

@Override
public boolean equals(Object obj)  {
	
    if (obj == this) return true;
		
    if (obj instanceof CircularList)  {
		
        CircularList<?> other = (CircularList<?>) obj;
			
        return first == null ? other.first == null : first.equals(other.first);
			
    
		}
    return false;
		

	}


}
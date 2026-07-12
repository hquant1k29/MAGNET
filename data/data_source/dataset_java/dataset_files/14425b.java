public class GPTCloneBench  {

@Override
public boolean equals(Object object)  {
	
    if (object instanceof CircularList)  {
		
        CircularList<?> other = (CircularList<?>) object;
			
        return Objects.equals(this.first, other.first);
			
    
		}
    return false;
		

	}


}
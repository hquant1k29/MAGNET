public class GPTCloneBench  {

@Override
public boolean equals(Object object)  {
	
    if (this == object) return true;
		
    if (!(object instanceof CircularList<?>)) return false;
		
    CircularList<?> other = (CircularList<?>) object;
		
    return first.equals(other.first);
		

	}


}
public class GPTCloneBench  {

 @Override
public boolean equals(Object obj)  {
	
    if (!(obj instanceof CircularList))
        return false;
		    CircularList<?> other = (CircularList<?>) obj;
		
    return (this.first == null && other.first == null) 
    || (this.first != null && this.first.equals(other.first));
		

	}


}
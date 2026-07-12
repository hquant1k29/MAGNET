public class GPTCloneBench  {

public boolean equals(Object o)  {
	
    if (o == this) return true;
		
    if (!(o instanceof CircularList)) return false;
		
    CircularList<?> cl = (CircularList<?>) o;
		
    return (first == null) ? (cl.first == null) : first.equals(cl.first);
		

	}


}
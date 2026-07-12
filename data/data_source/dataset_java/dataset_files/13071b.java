public class GPTCloneBench  {

public boolean equals(Object object)  {
	
    if (object == this) return true;
		
    if (!(object instanceof CircularList)) return false;
		
    CircularList<?> list = (CircularList<?>) object;
		
    Element<?> e1 = first;
		
    do  {
		
        if (!e1.equals(list.first)) return false;
			
        e1 = e1.next;
			
    
		} while (e1 != first);
		
    return true;
		

	}


}
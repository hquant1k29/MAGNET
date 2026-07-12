public class GPTCloneBench  {

public Key secondMaxKey()  {
	
    if(size() < 2) return null;
		
    Node previous = null;
		
    Node current = null;
		
    if (first.key.compareTo(first.next.key) > 0)  {
		
        current = first;
			
        previous = first.next;
			
    
		} else  {
		
        current = first.next;
			
        previous = first;
			
    
		}
    for (Node i = first.next.next;
		 i != null;
		 i = i.next)  {
		
        if (i.key.compareTo(current.key) > 0)  {
			
            previous = current;
				
            current = i;
				
        
			} else if ((previous == null) || (i.key.compareTo(previous.key) > 0))  {
			
            previous = i;
				
        
			}
    
		}
    return previous.key;
		

	}


}
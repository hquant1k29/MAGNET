public class GPTCloneBench  {

public void insertNodeAfter (E nVal, E curVal)  {
	
    Node < E > prev = findPrevOf (curVal);
		
    Node < E > curr;
		
    if (prev == null)  {
		
        curr = head;
			
    
		} else  {
		
        curr = prev.getNext ();
			
    
		}
    Node < E > newNode = new Node < E > (nVal);
		
    if (curr != null)  {
		
        insert (curr, curr.getNext (), newNode);
			
    
		} else  {
		
        insert (curr, curr, newNode);
			
    
		}

	}


}
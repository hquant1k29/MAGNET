public class GPTCloneBench  {

public void insertNodeAfter (E nVal, E curVal)  {
	
    Node < E > curr = null;
		
    Node < E > prev = findPrevOf (curVal);
		
    if (prev == null)  {
		
        curr = head;
			
    
		} else  {
		
        curr = prev.getNext ();
			
    
		}
    Node < E > newNode = new Node < E > (nVal);
		
    insert (prev, curr == null ? curr : curr.getNext (), newNode);
		

	}


}
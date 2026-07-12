public class GPTCloneBench  {

public void insertNodeAfter(E nVal, E curVal)  {
	
    Node < E > prevNode = findPrevOf(curVal == null ? null : curVal.getNext());
		
    Node < E > newNode = new Node < E > (nVal);
		
    if (prevNode == null)  {
		
        newNode.setNext(head);
			
        head = newNode;
			
    
		} else  {
		
        newNode.setNext(prevNode.getNext());
			
        prevNode.setNext(newNode);
			
    
		}

	}


}
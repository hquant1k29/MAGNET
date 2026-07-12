public class GPTCloneBench  {

public void insertNodeAfter (E nVal, E curVal)  {
	
    Node < E > prev = findNode(curVal);
		
    Node < E > newNode = new Node < E > (nVal);
		
    if(prev == null)  {
		
       newNode.setNext(head);
			
       head = newNode;
			
    
		} else  {
		
       newNode.setNext(prev.getNext());
			
       prev.setNext(newNode);
			
    
		}

	}


}
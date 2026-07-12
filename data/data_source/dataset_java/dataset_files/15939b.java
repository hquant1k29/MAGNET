public class GPTCloneBench  {

public void insertNodeAfter(E nVal, E curVal)  {
	
    Node < E > newNode = new Node < E > (nVal);
		
    if (isEmpty())  {
		
        head = newNode;
			
    
		} else  {
		
        Node < E > prevNode = findNode(curVal);
			
        newNode.setNext(prevNode.getNext());
			
        prevNode.setNext(newNode);
			
    
		}

	}


}
public class GPTCloneBench  {

public void insertNodeAfter(E nVal, E curVal)  {
	
    Node < E > prev = findNode(curVal);
		
    if(prev != null)  {
		
       Node < E > newNode = new Node < E > (nVal, prev.getNext());
			
       prev.setNext(newNode);
			 
    
		}

	}


}
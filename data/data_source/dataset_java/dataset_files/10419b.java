public class GPTCloneBench  {

public void insertNodeAfter(E nVal, E curVal)  {
	
    Node < E > target = findNode(curVal);
		
    Node < E > newNode = new Node < E > (nVal);
		
    if(target != null)  {
		
       newNode.setNext(target.getNext());
			
       target.setNext(newNode);
			
    
		}

	}


}
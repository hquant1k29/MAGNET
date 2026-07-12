public class GPTCloneBench  {

public void insertNodeAfter(E nVal, E curVal)  {
	
    Node < E > current = findNode(curVal);
		
    Node < E > newNode = new Node < E > (nVal);
		
    newNode.setNext(current.getNext());
		
    current.setNext(newNode);
		

	}


}
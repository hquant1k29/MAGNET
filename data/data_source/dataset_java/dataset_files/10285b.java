public class GPTCloneBench  {

public void insertNodeAfter(E nVal, E curVal)  {
	
    Node < E > targetNode = findNode(curVal);
		
    Node < E > newNode = new Node < E > (nVal);
		
    newNode.setNext(targetNode.getNext());
		
    targetNode.setNext(newNode);
		

	}


}
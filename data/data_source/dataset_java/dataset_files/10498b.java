public class GPTCloneBench  {

public void insertNodeAfter(E nVal, E curVal)  {
	
    Node < E > curr = findNode(curVal);
		
    if(curr != null)  {
		
       Node < E > newNode = new Node < E >(nVal);
			 
       newNode.setNext(curr.getNext());
			
       curr.setNext(newNode);
			
    
		} 

	}


}
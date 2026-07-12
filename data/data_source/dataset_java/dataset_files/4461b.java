public class GPTCloneBench  {

Node reverseVariant (Node n, Node p)  {
	
    if (n == null) return null;
		
    if (n.next == null)  {
		
        n.next = p;
			
        return n;
			
    
		}
    Node r = reverseVariant (n.next, n);
		
    n.next = p;
		
    return r;
		

	}


}
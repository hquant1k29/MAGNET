public class GPTCloneBench  {

Node reverse (Node n, Node p)  {
	
    if (n != null)  {
		
        Node r = (n.next != null) ? reverse(n.next, n) : n;
			
        n.next = p;
			
        return r;
			
    
		}
    return null;
		

	}


}
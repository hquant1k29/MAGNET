public class GPTCloneBench  {

Node reverse3 (Node n, Node p)  {
	
    if (n == null) return null;
		
    if (n.next == null)  {
		
        n.next = p;
			
        return n;
			
    
		}
    Node r = reverse3 (n.next, n);
		
    n.next = p;
		
    return r;
		

	}


}
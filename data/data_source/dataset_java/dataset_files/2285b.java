public class GPTCloneBench  {

Node reverse (Node n, Node p)  {
	
    if (n == null) return null;
		
    if (n.next == null)  {
		
        n.next = p;
			
        return n;
			
    
		}
    Node tmp = n.next;
		
    n.next = p;
		
    Node r = reverse (tmp, n);
		
    return r;
		

	}


}
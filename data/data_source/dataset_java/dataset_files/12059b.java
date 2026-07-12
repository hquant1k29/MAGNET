public class GPTCloneBench  {

Node reverse (Node n, Node p)  {
	
    if (n == null) return null;
		
    Node r = n.next != null ? reverse(n.next, n) : n;
		
    if (n != null)
        n.next = p;
		
    return r;
		

	}


}
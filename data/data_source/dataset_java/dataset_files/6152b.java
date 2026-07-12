public class GPTCloneBench  {

Node reverse (Node n, Node p)  {
	
    if (n == null) return null;
		
    if (n.next == null)  {
		
        n.next = p;
			
        return n;
			
    
		}
    Node temp = n.next;
		
    n.next = p;
		
    return reverse (temp, n);
		

	}


}
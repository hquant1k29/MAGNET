public class GPTCloneBench  {

Node reverse (Node n, Node p)  {
	
    Node r = null;
		
    if (n != null && n.next != null)  {
		
        r = reverse(n.next, n);
			
    
		}
    if(n != null)
        n.next = p;
		
    return (r != null) ? r : n;
		

	}


}
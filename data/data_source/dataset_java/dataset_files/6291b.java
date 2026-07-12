public class GPTCloneBench  {

Node reverse (Node n, Node p)  {
	
    if (n == null || n.next == null)  {
		
        if(n != null)
            n.next = p;
			
        return n;
			
    
		}else  {
		
        Node r = reverse(n.next, n);
			
        n.next = p;
			
        return r;
			
    
		}

	}


}
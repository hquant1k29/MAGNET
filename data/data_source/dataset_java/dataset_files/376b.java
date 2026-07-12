public class GPTCloneBench  {

 Node recursiveReverse(Node n, Node prev)  {
	
    if (n == null) 
        return null;
		
    if (n.next == null)  {
		
        n.next = prev;
			
        return n;
			
    
		}
    Node rev = recursiveReverse(n.next, n);
		
    n.next = prev;
		
    return rev;
		

	}


}
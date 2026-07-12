public class GPTCloneBench  {

Node reverse (Node n, Node p)  {
	
    if (n == null) return p;
		
    Node nextNode = n.next;
		
    n.next = p;
		
    return (nextNode != null) ? reverse(nextNode, n) : n;
		

	}


}
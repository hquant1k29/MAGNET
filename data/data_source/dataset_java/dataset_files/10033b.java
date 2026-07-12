public class GPTCloneBench  {

Node reverse(Node node, Node prev)  {
	
    Deque<Node> stack = new ArrayDeque<>();
		
    while (node != null)  {
		
        stack.push(node);
			
        node = node.next;
			
    
		}
    node = stack.pop();
		
    while (!stack.isEmpty())  {
		
        node.next = stack.pop();
			
        node = node.next;
			
    
		}
    node.next = null;
		
    return node;
		

	}


}
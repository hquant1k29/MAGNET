public class GPTCloneBench  {

 public static boolean hasLoop(Node root)  {
	
    if (root == null) return false;
		
    Node current = root;
		
    Node next = root;
		    while (next != null && next.next != null)  {
		
        current = current.next;
			
        next = next.next.next;
			
        if (current == next)  {
			
            return true;
				
        
			}
    
		} 
    return false;
		

	}


}
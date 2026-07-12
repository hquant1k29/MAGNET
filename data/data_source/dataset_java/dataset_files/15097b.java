public class GPTCloneBench  {

 public static boolean hasLoop(Node root)  {
	
    if (root == null) return false;
		
    Node slow = root;
		
    Node fast = root.next;
		    while (true)  {
		
        if (fast == null || fast.next == null)  {
			
            return false;
				
        
			} else if (fast == slow || fast.next == slow)  {
			
            return true;
				
        
			} else  {
			
            slow = slow.next;
				
            fast = fast.next.next;
				
        
			}
    
		}

	}


}
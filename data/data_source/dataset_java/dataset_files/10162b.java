public class GPTCloneBench  {

 public static boolean hasLoop(Node root)  {
	
    if (root == null) return false;
		
    Node anchor = root;
		
    Node diver = root.next;
		    while (diver != null && diver.next != null)  {
		
        if (anchor == diver || anchor == diver.next)  {
			
            return true;
				
        
			} else  {
			
            anchor = anchor.next;
				
            diver = diver.next.next;
				
        
			}
    
		}
    return false;
		

	}


}
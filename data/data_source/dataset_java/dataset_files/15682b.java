public class GPTCloneBench  {

 public static boolean hasLoop(Node root)  {
	
    if (root == null) return false;
		
    Node active = root;
		
    Node inactive = root.next;
		    while (inactive != null && inactive.next != null)  {
		
        if (active == inactive || active == inactive.next)  {
			
            return true;
				
        
			} else  {
			
            active = active.next;
				
            inactive = inactive.next.next;
				
        
			}
    
		} 
    return false;
		

	}


}
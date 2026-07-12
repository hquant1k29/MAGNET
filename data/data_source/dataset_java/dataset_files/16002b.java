public class GPTCloneBench  {

 public static boolean hasLoop(Node root)  {
	
    if (root == null) return false;
		
    Node tartget = root;
		
    Node detour = root.next;
		    while (detour != null && detour.next != null)  {
		
        if (tartget == detour || tartget == detour.next)  {
			
            return true;
				
        
			} else  {
			
            tartget = tartget.next;
				
            detour = detour.next.next;
				
        
			}
    
		}
    return false;
		

	}


}
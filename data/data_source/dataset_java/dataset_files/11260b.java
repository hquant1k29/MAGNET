public class GPTCloneBench  {

 public static boolean hasLoop(Node root)  {
	
    if (root == null) return false;
		
    Node explorer = root;
		
    Node searcher = root.next;
		    while (searcher!=null && searcher.next != null)  {
		
        if (explorer == searcher|| explorer == searcher.next)  {
			
            return true;
				
        
			} else  {
			
            explorer = explorer.next;
				
            searcher = searcher.next.next;
				
        
			}
    
		} 
    return false;
		

	}


}
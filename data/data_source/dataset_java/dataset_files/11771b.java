public class GPTCloneBench  {

 public static boolean hasLoop(Node root)  {
	
    if (root == null) return false;
		
    Node walker = root;
		
    Node runner = root;
		    while(runner.next != null && runner.next.next != null)  {
		 
        walker = walker.next;
			
        runner = runner.next.next;
			
        if (walker == runner)  {
			
            return true;
				
        
			} 
    
		}
    return false;
		

	}


}
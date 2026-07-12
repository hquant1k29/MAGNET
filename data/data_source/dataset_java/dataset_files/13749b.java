public class GPTCloneBench  {

 public static boolean hasLoop(Node root)  {
	
    if (root == null) return false;
		
    Node crawler = root;
		
    Node runner = root.next;
		    while (runner != null && runner.next != null)  {
		
        if (crawler == runner || crawler == runner.next)  {
			 
            return true;
				
        
			} else  {
			
            crawler = crawler.next;
				
            runner = runner.next.next;
				
        
			}
    
		}
    return false;
		

	}


}
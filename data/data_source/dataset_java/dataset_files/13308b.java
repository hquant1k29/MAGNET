public class GPTCloneBench  {

public static boolean hasLoop(Node root)  {
	
    HashMap<Node, Boolean> visitedNodes = new HashMap<>();
		
    while (root != null)  {
		
        if (visitedNodes.containsKey(root))  {
			
            return true;
				
        
			}
        visitedNodes.put(root, true);
			
        root = root.next;
			
    
		}
    return false;
		

	}


}
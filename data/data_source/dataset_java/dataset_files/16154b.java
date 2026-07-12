public class GPTCloneBench  {

public static boolean hasLoop (Node root)  {
	
    HashSet<Node> nodes = new HashSet<>();
		
    while (root != null)  {
		
        if (nodes.contains(root))  {
			
            return true;
				
        
			}
        nodes.add(root);
			
        root = root.next;
			
    
		}
    return false;
		

	}


}
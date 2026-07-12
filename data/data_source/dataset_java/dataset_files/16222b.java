public class GPTCloneBench  {

public static boolean hasLoop (Node root)  {
	
    if (root == null) return false;
		
    Node curr = root;
		
    while (curr != null && curr.visited != true)  {
		
        curr.visited = true;
			
        curr = curr.next;
			
    
		}
    if (curr == null) return false;
		
    return true;
		

	}


}
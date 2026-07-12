public class GPTCloneBench  {

public static boolean hasLoop(Node root)  {
	
    if (root == null) return false;
		
    Node turtle = root;
		
    Node hare = root;
		    while (true)  {
		
        turtle = turtle.next;
			        if(hare.next != null)
            hare = hare.next.next;
			 
        else 
            return false;
			                  if(turtle == null || hare == null) 
            return false;
			        if(turtle == hare) 
            return true;
			
    
		}

	}


}
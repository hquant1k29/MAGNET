public class GPTCloneBench  {

 public void remove (E element)  {
	
    Node n = head;
		
    Node prev = null;
		
    Node next = null;
		
    while (n != null && !n.data.equals (element))  {
		
        next = n.previous;
			
        prev = n;
			
        n = next;
			
    
		}
    if (n == null)  {
		
        System.out.println ("Element " + element + " not found.");
			
    
		} else  {
		
        if (prev == null)  {
			
            head = n.previous;
				
        
			} else  {
			
            prev.previous = n.previous;
				
        
			}
        n.previous = null;
			
        System.out.println ("Element " + element + " removed.");
			
    
		}   

	}


}
public class GPTCloneBench  {

 public void remove (E element)  {
	
    Node n = head;
		
    Node previous = null;
		
    while (n != null && !n.data.equals (element))  {
		
        previous = n;
			
        n = n.previous;
			
    
		}
    if (n == null)  {
		
        System.out.println ("Element " + element + " not found.");
			
    
		} else  {
		
        if (previous == null)  {
			
            head = n.previous;
				
        
			} else  {
			
            previous.previous = n.previous;
				
        
			}
        n.previous = null;
			
        System.out.println ("Element " + element + " removed.");
			
    
		}

	}


}
public class GPTCloneBench  {

 public void remove (E element)  {
	
    Node prev = null;
		
    Node n = head;
		
    while (n != null && !n.data.equals(element))  {
		
        prev = n;
			
        n = n.previous;
			
    
		}
    if (n == null)  {
		
        System.out.println("Element " + element + " not found.");
			
    
		} else  {
		
        if (prev == null)  {
			
            head = n.previous;
				
        
			} else  {
			
            prev.previous = n.previous;
				
        
			}
        n.previous = null;
			
        System.out.println("Element " + element + " removed.");
			
    
		}

	}


}
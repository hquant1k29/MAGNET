public class GPTCloneBench  {

public void remove (E element)  {
	
    Node<E> current = head;
		
    while (current != null)  {
		
        if (current.data.equals(element))  {
			
            if (head.data.equals(element))  {
				
                head = head.next;
					
            
				} else  {
				
                current.prev.next = current.next;
					
            
				}
            System.out.println("Element " + element + " removed.");
				
            return;
				
        
			}
        current = current.next;
			
    
		}
    System.out.println("Element " + element + " not found.");
		

	}


}
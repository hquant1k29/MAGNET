public class GPTCloneBench  {

public void remove(E element)  {
	
    for (Node<E> x = head;
		 x != null;
		 x = x.next)  {
		
        if (element.equals(x.item))  {
			
            unlink(x);
				
            System.out.println("Element " + element + " removed.");
				
            return;
				
        
			}
    
		}
    System.out.println("Element " + element + " not found.");
		

	}


}
public class GPTCloneBench  {

 public void inOrder()  {
	
        if (m_root == null)  {
		
            return;
			
        
		}
        PriorityQueue < BSTNode > myQueue = new PriorityQueue < BSTNode > ();
		
        BSTNode current = m_root;
		
        while (current != null)  {
		
            myQueue.add(current);
			
            current = current.getLeft();
			
        
		}
        while (! myQueue.isEmpty())  {
		
            current = (BSTNode) myQueue.poll();
			
            System.out.print(current.getInfo() + " ");
			
            if (current.getRight() != null)  {
			
                current = current.getRight();
				
                while (current != null)  {
				
                    myQueue.add(current);
					
                    current = current.getLeft();
					
                
				}
            
			}
        
		}

	}


}
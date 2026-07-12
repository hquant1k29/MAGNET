public class GPTCloneBench  {

  public void inOrder()  {
	
        if (m_root == null)  {
		
            return;
			
        
		}
        Queue < BSTNode > myQueue = new LinkedList < BSTNode > ();
		
        BSTNode current = m_root;
		
        while (current != null)  {
		
            myQueue.offer(current);
			
            current = current.getLeft();
			
        
		}
        while (! myQueue.isEmpty())  {
		
            current = (BSTNode) myQueue.poll();
			
            System.out.print(current.getInfo() + " ");
			
            if (current.getRight() != null)  {
			
                current = current.getRight();
				
                while (current != null)  {
				
                    myQueue.offer(current);
					
                    current = current.getLeft();
					
                
				}
            
			}
        
		}

	}


}
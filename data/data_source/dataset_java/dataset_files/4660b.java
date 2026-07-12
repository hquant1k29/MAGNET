public class GPTCloneBench  {

 public void inOrder()  {
	
        if (m_root == null)  {
		
            return;
			
        
		}
        Collection < BSTNode > myCollection = new LinkedHashSet < BSTNode > ();
		
        BSTNode current = m_root;
		
        while (current != null)  {
		
            myCollection.add(current);
			
            current = current.getLeft();
			
        
		}
        for (BSTNode node: myCollection)  {
		
            System.out.print(node.getInfo() + " ");
			
            if (node.getRight() != null)  {
			
                current = node.getRight();
				
                while (current != null)  {
				
                    myCollection.add(current);
					
                    current = current.getLeft();
					
                
				}
            
			}
        
		}

	}


}
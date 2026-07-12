public class GPTCloneBench  {

 public void inOrder()  {
	
        if (m_root == null)  {
		
            return;
			
        
		}
        Set < BSTNode > mySet = new TreeSet < BSTNode > ();
		
        BSTNode current = m_root;
		
        while (current != null)  {
		
            mySet.add(current);
			
            current = current.getLeft();
			
        
		}
        for (BSTNode node: mySet)  {
		
            System.out.print(node.getInfo() + " ");
			
            if (node.getRight() != null)  {
			
                current = node.getRight();
				
                while (current != null)  {
				
                    mySet.add(current);
					
                    current = current.getLeft();
					
                
				}
            
			}
        
		}

	}


}
public class GPTCloneBench  {

public void inOrder3 ()  {
	
    if (m_root == null)  {
		
        return;
			
    
		}
    boolean notDone = true;
		
    Stack < BSTNode > nodeStack = new Stack < BSTNode > ();
		
    BSTNode curNode = m_root;
		
    while (notDone)  {
		
        if (curNode != null)  {
			
            nodeStack.push (curNode);
				
            curNode = curNode.getLeft ();
				
        
			} else  {
			
            if (! nodeStack.isEmpty ())  {
				
                curNode = (BSTNode) nodeStack.pop ();
					
                System.out.print (curNode.getInfo () + " ");
					
                curNode = curNode.getRight ();
					
            
				} else  {
				
                notDone = false;
					
            
				}
        
			}
    
		}

	}


}
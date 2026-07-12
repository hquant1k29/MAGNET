public class GPTCloneBench  {

public void inOrder2 ()  {
	
    if (m_root == null)  {
		
        return;
			
    
		}
    Stack < BSTNode > nodeStack = new Stack < BSTNode > ();
		
    BSTNode curNode = m_root;
		
    while (curNode != null)  {
		
        nodeStack.push (curNode);
			
        curNode = curNode.getLeft ();
			
    
		}
    while (! nodeStack.isEmpty ())  {
		
        curNode = (BSTNode) nodeStack.pop ();
			
        System.out.print (curNode.getInfo () + " ");
			
        if (curNode.getRight () != null)  {
			
            curNode = curNode.getRight ();
				
            while (curNode != null)  {
				
                nodeStack.push (curNode);
					
                curNode = curNode.getLeft ();
					
            
				}
        
			}
    
		}

	}


}
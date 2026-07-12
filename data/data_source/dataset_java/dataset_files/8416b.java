public class GPTCloneBench  {

 public void inOrder() 
     {
	 
        if (m_root == null) 
            return;
		 
          
        Deque<BSTNode> myDeque = new ArrayDeque<BSTNode>();
		 
      
        BSTNode current = m_root;
		 
        while(current!=null) 
         {
		 
            myDeque.addLast(current);
			 
            current=current.getLeft();
			 
        
		} 
          
        while(!myDeque.isEmpty()) 
         {
		 
            // pop the node 
            current=myDeque.removeLast();
			 
            System.out.print(current.getInfo()+" ");
			 
            current=current.getRight();
			 
              
            while(current!=null) 
             {
			 
                myDeque.addLast(current);
				 
                current=current.getLeft();
				 
            
			} 
        
		} 

	}


}